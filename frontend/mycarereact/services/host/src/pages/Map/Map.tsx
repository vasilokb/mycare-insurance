// import {
//   Box,
//   Typography,
//   List,
//   ListItem,
//   ListItemButton,
//   ListItemText,
// } from '@mui/material';
// import { useEffect, useState } from 'react';

// import { useGetMyCity } from './hooks/useGetMyCity';

// import {
//   YMap,
//   YMapDefaultSchemeLayer,
//   YMapDefaultFeaturesLayer,
//   YMapMarker,
//   reactify,
// } from './../../shared/lib/ymaps';
// import type { YMapLocationRequest } from 'ymaps3';
// import style from './Map.module.scss';

// interface Office {
//   city: string;
//   coordinates: [number, number];
// }
// /* Сейчас моковые данные. План по реализации: 1. Создаем офис в админ панели, далее здесь получаем офисы с координатами и просто отрисовываем массив объектов по примеру */
// const officesArray: Office[] = [
//   {
//     city: 'Москва',
//     coordinates: [37.6176, 55.7558],
//   },
//   {
//     city: 'Ростов-на-Дону',
//     coordinates: [39.72, 47.2357],
//   },
//   {
//     city: 'Воронеж',
//     coordinates: [39.2089, 51.6755],
//   },
//   {
//     city: 'Краснодар',
//     coordinates: [38.9753, 45.0355],
//   },
// ];

// export const MapOffices = () => {
//   const [city, setCity] = useState<string | undefined>();
//   const [locationState, setLocationState] = useState<YMapLocationRequest | null>(null);

//   const { location: userLocation, cityLoading } = useGetMyCity();

//   useEffect(() => {
//     if (userLocation) {
//       setCity(userLocation.city);
//       setLocationState({
//         zoom: 9,
//         center: [userLocation.longitude, userLocation.latitude],
//       });
//     }
//   }, [userLocation]);

//   const handleCityClick = (office: Office) => {
//     setLocationState({
//       zoom: 11,
//       center: office.coordinates,
//     });
//     setCity(office.city);
//   };

//   return (
//     <Box
//       sx={{
//         width: '100%',
//         display: 'flex',
//         flexDirection: 'column',
//         justifyContent: 'center',
//         alignItems: 'center',
//         my: 2,
//       }}
//     >
//       {cityLoading ? (
//         <Typography variant='h5'>Ищем ваш город...</Typography>
//       ) : (
//         <Typography variant='h5'>Выбранный город: {city || 'Не определен'}</Typography>
//       )}
//       <Box
//         sx={{
//           display: 'flex',
//           gap: '15px',
//           alignItems: 'flex-start',
//         }}
//       >
//         <div className={style.mapWrapper}>
//           {locationState ? (
//             <YMap location={reactify.useDefault(locationState, [locationState])}>
//               <YMapDefaultSchemeLayer />
//               <YMapDefaultFeaturesLayer />

//               {officesArray.map((office) => (
//                 <YMapMarker key={office.city} coordinates={office.coordinates}>
//                   <Box
//                     sx={{
//                       width: 12,
//                       height: 12,
//                       borderRadius: '50%',
//                       background: 'red',
//                       border: '2px solid white',
//                     }}
//                   />
//                 </YMapMarker>
//               ))}
//             </YMap>
//           ) : (
//             <Box
//               sx={{
//                 display: 'flex',
//                 alignItems: 'center',
//                 justifyContent: 'center',
//                 height: '100%',
//                 border: '1px solid #ccc',
//               }}
//             >
//               <Typography>Загрузка карты...</Typography>
//             </Box>
//           )}
//         </div>

//         <List sx={{ border: '1px solid #ccc', borderRadius: '4px', width: '200px' }}>
//           {officesArray.map((el) => (
//             <ListItem key={el.city} disablePadding>
//               <ListItemButton onClick={() => handleCityClick(el)}>
//                 <ListItemText primary={el.city} />
//               </ListItemButton>
//             </ListItem>
//           ))}
//         </List>
//       </Box>
//     </Box>
//   );
// };
