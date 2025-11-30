import { Routes } from '@angular/router';
import { HomeAdmiComponent } from './components/administrador/home/home';
import { LoginComponent } from './components/login/login';
import { FacturacionesComponent } from './components/administrador/facturaciones/facturaciones';
import { ClientesComponent } from './components/administrador/clientes/clientes';
import { roleGuard } from './guards/role.guard';

const ADMIN_ROLES=['ADMINISTRADOR'];
const MES_ROLES=['MESERO'];
const COC_ROLES=['COCINERO'];
export const routes: Routes = [
  {
    path: 'login',
    component: LoginComponent,
  },
//PERMISOS DE NAVEGACION NETAMENTE PARA EL ADMINISTRADOR
  {
    path: 'Empleados',
    loadComponent: () =>
      import('../app/components/administrador/empleados/empleados').then(
        (m) => m.EmpleadosComponent
      ),
      canActivate:[roleGuard(ADMIN_ROLES)],
  },

  {
    path: 'Roles',
    loadComponent: () =>
      import('../app/components/administrador/roles/roles').then((m) => m.RolesComponent),
    canActivate:[roleGuard(ADMIN_ROLES)],
  },

  {
    path: 'Mesas',
    loadComponent: () =>
      import('../app/components/administrador/mesas/mesas').then((m) => m.MesasComponent),
    canActivate:[roleGuard(ADMIN_ROLES)],
  },

  {
    path: 'Productos',
    loadComponent: () =>
      import('../app/components/administrador/productos/productos').then(
        (m) => m.ProductosComponent
      ),
    canActivate:[roleGuard(ADMIN_ROLES)],
  },

  {
    path: 'Metodo',
    loadComponent: () =>
      import('../app/components/administrador/metodo-pago/metodo-pago').then(
        (m) => m.MetodoPagoComponent
      ),
    canActivate:[roleGuard(ADMIN_ROLES)],
  },

  {
    path: 'home/administrador',
    component: HomeAdmiComponent,
    canActivate:[roleGuard(ADMIN_ROLES)],
    children: [
      {
        path: 'Facturas',
        component: FacturacionesComponent,
        canActivate:[roleGuard(ADMIN_ROLES)],
      },

      {
        path: 'Clientes',
        component: ClientesComponent,
        canActivate:[roleGuard(ADMIN_ROLES)],
      },
    ],
  },

  //PERMISOS DE NAVEGACION NETAMENTE PARA EL MESERO
  //PERMISOS DE NAVEGACION NETAMENTE PARA EL COCINERO

  { path: '', redirectTo: '/login', pathMatch: 'full' },
];
