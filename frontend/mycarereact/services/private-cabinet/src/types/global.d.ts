declare global {
  interface Window {
    __userPersonalInfoHandlers?: { save: () => void; cancel: () => void };
  }
}

export {};
