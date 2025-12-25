interface IconProps extends React.SVGProps<SVGSVGElement> {
  color?: string;
  width?: string;
  height?: string;
}
export const ProfileIcon = ({
  color = 'currentColor',
  width = '100%',
  height = '100%',
  ...props
}: IconProps) => (
  <svg
    xmlns='http://www.w3.org/2000/svg'
    viewBox='0 0 37 36'
    fill='none'
    width={width}
    height={height}
    {...props}
  >
    <path
      d='M18.5 19.5C22.6421 19.5 26 16.1421 26 12C26 7.85786 22.6421 4.5 18.5 4.5C14.3579 4.5 11 7.85786 11 12C11 16.1421 14.3579 19.5 18.5 19.5ZM18.5 19.5C21.6826 19.5 24.7348 20.7643 26.9853 23.0147C29.2357 25.2652 30.5 28.3174 30.5 31.5M18.5 19.5C15.3174 19.5 12.2652 20.7643 10.0147 23.0147C7.76428 25.2652 6.5 28.3174 6.5 31.5'
      stroke={color}
      strokeWidth='2.5'
      strokeLinecap='round'
      strokeLinejoin='round'
    />
  </svg>
);

export default ProfileIcon;

