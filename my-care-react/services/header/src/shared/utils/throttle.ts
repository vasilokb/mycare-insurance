export const throttle = (fn: (args: unknown[]) => void, delay: number) => {
  let timerId: NodeJS.Timeout;
  return (...args: unknown[]) => {
    if (timerId) return;

    timerId = setTimeout(() => {
      fn(args);
      timerId = null;
    }, delay);
  };
};
