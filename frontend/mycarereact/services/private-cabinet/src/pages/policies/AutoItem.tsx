// import { Button, Divider, Typography } from '@mui/material';
// import { FC, useMemo } from 'react';
// import { useNavigate, useParams } from 'react-router-dom';

// import {
//   AviationProgramInfo,
//   AviationTransferInfo,
//   TravelInsuranceConditions,
//   TravelProgramInfo,
//   useTravelClaims,
// } from 'entities/travel';
// import { Alert, Card, Loader } from 'shared/ui';
// import { getDate, getDaysForExpire } from 'shared/utils';

// const AutoItem: FC = () => {
//   const navigate = useNavigate();
//   const idFromparams = useParams()?.id ?? null;

//   const { claims, isError, isLoading } = useTravelClaims();

//   const claim = useMemo(
//     () => claims.find((item) => item.travelInsuranceId === idFromparams),
//     [idFromparams, claims]
//   );

//   if (isError) return <Typography>При получении данных произошла ошибка</Typography>;

//   return (
//     <div>
//       <Button onClick={() => navigate(-1)}>Назад</Button>
//       {isLoading && <Loader key='loader' />}
//       {claim ? (
//         <>
//           <Alert status={claim.insuranceStatus} rejectionReport={claim.rejectionReport} />
//           <br />
//           <Typography textAlign='right' variant='h4'>
//             Полис страхования: {claim.aviationProgram ? 'Авиация' : 'Путешествие'}
//           </Typography>
//           <br />
//           <Card withScale={false}>
//             <Typography>Номер заявки: {claim.travelInsuranceId}</Typography>
//             <Typography>Дата подачи: {getDate(claim.creationDate)}</Typography>
//             {claim.insuranceStatus === 'APPROVED' && (
//               <>
//                 <Divider sx={{ my: 1 }} />
//                 {getDaysForExpire(claim.endDate) > 30 && (
//                   <Button sx={{ mr: 2 }} variant='contained'>
//                     <Typography>Продлить</Typography>
//                   </Button>
//                 )}
//                 <Button variant='contained'>
//                   <Typography>Подать заявку на выплату</Typography>
//                 </Button>
//               </>
//             )}
//             {claim.insuranceStatus === 'PENDING' && (
//               <>
//                 <Divider sx={{ my: 1 }} />
//                 <Button variant='contained'>
//                   <Typography>Отклонить</Typography>
//                 </Button>
//               </>
//             )}
//           </Card>
//           <br />
//           {claim.travelProgram && <TravelProgramInfo program={claim.travelProgram} />}
//           {claim.aviationProgram && (
//             <>
//               <AviationProgramInfo program={claim.aviationProgram} />
//               <br />
//               <AviationTransferInfo program={claim.aviationProgram} />
//             </>
//           )}
//           <br />
//           <TravelInsuranceConditions claim={claim} />
//         </>
//       ) : (
//         <Typography variant='h5'>Заявка не найден</Typography>
//       )}
//     </div>
//   );
// };

// export default AutoItem;
