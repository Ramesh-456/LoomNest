import type { HttpInterceptorFn } from '@angular/common/http';

export const loomnestInterceptor: HttpInterceptorFn = (req, next) => {
  return next(req);
};
