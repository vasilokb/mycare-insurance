import { useEffect, useState } from 'react';

export const useGetMyCity = () => {
  const [location, setLocation] = useState(null);
  const [error, setError] = useState(null);
  const [city, setCity] = useState(null);

  useEffect(() => {
    if ('geolocation' in navigator) {
      navigator.geolocation.getCurrentPosition(
        (position) => {
          const { latitude, longitude } = position.coords;
          setLocation({ latitude, longitude });
          fetch(
            `https://nominatim.openstreetmap.org/reverse?lat=${latitude}&lon=${longitude}&format=json`
          )
            .then((response) => response.json())
            .then((data) => {
              const city = data.address.city || data.address.town || data.address.village;
              setCity(city);
            })
            .catch((error) => setError(error));
        },
        (error) => {
          setError(error.message);
        }
      );
    } else {
      setError('Geolocation не поддерживается браузером');
    }
  }, []);
  return { location, error, city };
};
