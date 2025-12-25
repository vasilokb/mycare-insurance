import { newsApi } from 'redux/service/NewsApi';
import { autoApi } from './service/AutoApi';
import { aviationApi } from './service/AviationApi';
import { commercialApi } from './service/CommercialApi';
import { flatApi } from './service/FlatApi';
import { houseApi } from './service/HouseApi';
import { travelApi } from './service/TravelApi';
import { cargoApi } from './service/СargoApi';
import { constructionWorkApi } from './service/СonstructionWork';
import { DMSApi } from './service/DMSApi';
import { buildingApi } from './service/BuildingApi';

export const adminPanelreducer = {
  [newsApi.reducerPath]: newsApi.reducer,
  [travelApi.reducerPath]: travelApi.reducer,
  [autoApi.reducerPath]: autoApi.reducer,
  [aviationApi.reducerPath]: aviationApi.reducer,
  [houseApi.reducerPath]: houseApi.reducer,
  [flatApi.reducerPath]: flatApi.reducer,
  [cargoApi.reducerPath]: cargoApi.reducer,
  [constructionWorkApi.reducerPath]: constructionWorkApi.reducer,
  [commercialApi.reducerPath]: commercialApi.reducer,
  [DMSApi.reducerPath]: DMSApi.reducer,
  [buildingApi.reducerPath]: buildingApi.reducer,
};

export const adminPanelmiddleware = [
  newsApi.middleware,
  travelApi.middleware,
  autoApi.middleware,
  aviationApi.middleware,
  houseApi.middleware,
  flatApi.middleware,
  cargoApi.middleware,
  constructionWorkApi.middleware,
  commercialApi.middleware,
  DMSApi.middleware,
  buildingApi.middleware,
];
