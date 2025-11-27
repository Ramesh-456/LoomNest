import { Injectable, signal } from '@angular/core';
import { Client, IMessage } from '@stomp/stompjs';

@Injectable({
  providedIn: 'root'
})
export class WebSocketService {
  private stompClient: Client | null = null;
  private connected = signal(false);
  private lastError = signal<string | null>(null);
  private lastMessage = signal<any>(null);

  public isConnected = this.connected;
  public error = this.lastError;
  public message = this.lastMessage;

  connect(): void {
    const wsUrl = 'ws://localhost:8090/ws';
    this.stompClient = new Client({
      brokerURL: wsUrl,
      connectHeaders: { 'X-AUTH-TOKEN': 'websocket' },
      debug: () => {},
      reconnectDelay: 5000,
      heartbeatIncoming: 1000,
      heartbeatOutgoing: 1000,
      onConnect: (frame) => {
        console.log(frame)
        this.connected.set(true);
        this.lastError.set(null);
        this.subscribeTopics();
      },
      onStompError: (frame) => {
        this.connected.set(false);
        this.lastError.set(frame.headers['message'] || 'STOMP error');
      },
      onWebSocketError: (event) => {
        this.connected.set(false);
        this.lastError.set('WebSocket error');
      },
      onDisconnect: () => {
        this.connected.set(false);
      }
    });
    this.stompClient.activate();
  }

  private subscribeTopics(): void {
    if (!this.stompClient) return;
    this.stompClient.subscribe('/topic/order-updates', (message: IMessage) => {
      console.log(message.body)
    });
    const userId = localStorage.getItem('userId');
    if (userId) {
      this.stompClient.subscribe(`/user/${userId}/queue/updates`, (message: IMessage) => {
        this.lastMessage.set(message.body);
      });
    }
  }

  disconnect(): void {
    if (this.stompClient && this.connected()) {
      this.stompClient.deactivate();
      this.connected.set(false);
    }
  }
}
