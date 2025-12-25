import { useEffect, useState } from 'react';

export const useGetMyCity = () => {
  const [location, setLocation] = useState(null);
  const [error, setError] = useState(null);
  const [city, setCity] = useState(null);
  const [loading, setLoading] = useState<boolean>(false);

  useEffect(() => {
    const fetchLocationUser = async (): Promise<void> => {
      try {
        const response = await fetch('https://get.geojs.io/v1/ip/geo.json');
        const data = await response.json();
        setLocation(data);
      } catch (error) {
        setLoading(!loading);
        console.log(error);
      } finally {
        setLoading(!!loading);
      }
    };
    fetchLocationUser();
  }, []);
  return { location, error, city, cityLoading: loading };
};
