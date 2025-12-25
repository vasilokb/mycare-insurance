interface IconProps extends React.SVGProps<SVGSVGElement> {
  color?: string;
  width?: string;
  height?: string;
}
export const NotificationsIcon = ({
  color = 'currentColor',
  width = '100%',
  height = '100%',
  ...props
}: IconProps) => (
  <svg
    xmlns='http://www.w3.org/2000/svg'
    viewBox='0 0 36 37'
    fill='none'
    width={width}
    height={height}
    {...props}
  >
    <path
      d='M15.45 32C15.7011 32.4567 16.0702 32.8375 16.5187 33.1028C16.9673 33.3681 17.4789 33.508 18 33.508C18.5211 33.508 19.0327 33.3681 19.4813 33.1028C19.9298 32.8375 20.2989 32.4567 20.55 32M9 12.5C9 10.1131 9.94821 7.82387 11.636 6.13604C13.3239 4.44821 15.6131 3.5 18 3.5C20.3869 3.5 22.6761 4.44821 24.364 6.13604C26.0518 7.82387 27 10.1131 27 12.5C27 23 31.5 26 31.5 26H4.5C4.5 26 9 23 9 12.5Z'
      stroke={color}
      strokeWidth='2.5'
      strokeLinecap='round'
      strokeLinejoin='round'
    />
  </svg>
);

export default NotificationsIcon;

