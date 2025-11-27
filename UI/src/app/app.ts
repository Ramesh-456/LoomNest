import { Component, OnInit, signal } from '@angular/core';
import { RouterModule } from '@angular/router';
import { WebSocketService } from './service/web-socket';

@Component({
  selector: 'app-root', 
  imports: [RouterModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit {
  protected readonly title = signal('UI');
  
  constructor(private websocketService: WebSocketService) {}
  
  ngOnInit(): void {
    this.websocketService.connect();
  }
}
