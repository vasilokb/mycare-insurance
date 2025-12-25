import {
  createContext,
  FC,
  ReactNode,
  useContext,
  useEffect,
  useState,
} from "react";

const ModeMap = {
  light: true,
  dark: true,
};

interface IProps {
  children: ReactNode;
}

type Mode = keyof typeof ModeMap;

const ThemeContext = createContext<Mode>("light");

export const ModeProvider: FC<IProps> = ({ children }) => {
  const storagedMode = localStorage.getItem("mode") as Mode;
  const defaultMode = storagedMode in ModeMap ? storagedMode : "light";
  const [theme, setTheme] = useState<Mode>(defaultMode);

  useEffect(() => {
    const handleStorageChange = (e: StorageEvent) => {
      const { key, newValue } = e;
      const typedNewValue = newValue as Mode;
      if (key === "mode" && typedNewValue in ModeMap) {
        setTheme(typedNewValue);
      }
    };
    window.addEventListener("storage", handleStorageChange);
    return () => {
      window.removeEventListener("storage", handleStorageChange);
    };
  }, []);

  return (
    <ThemeContext.Provider value={theme}>{children}</ThemeContext.Provider>
  );
};

export const useThemeMode = () => {
  const mode: Mode = useContext(ThemeContext);

  const toggleColorMode = (value?: Mode) => {
    const oldMode = localStorage.getItem("mode");
    if (ModeMap[value] && oldMode === value) return;

    const newMode = ModeMap[value]
      ? value
      : oldMode === "dark"
        ? "light"
        : "dark";

    window.dispatchEvent(
      new StorageEvent("storage", { key: "mode", newValue: newMode })
    );
    localStorage.setItem("mode", newMode);
  };

  return { mode, toggleColorMode };
};
