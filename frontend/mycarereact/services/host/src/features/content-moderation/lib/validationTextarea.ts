export const hasRepeatingChars = (text: string) => {
  return /(.)\1{2,}/gi.test(text);
};

export const hasTooManyCaps = (text: string) => {
  const capsRatio = text.replace(/[^A-ZА-ЯЁ]/g, '').length / text.length;
  return capsRatio > 0.4;
};

export const hasMinimumWords = (text: string) => {
  const words = text.trim().split(/\s+/);
  return words.length >= 3;
};
