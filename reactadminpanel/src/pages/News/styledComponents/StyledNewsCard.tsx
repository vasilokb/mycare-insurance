import styled from 'styled-components';

export const StyledNewsCard = styled.div`
  display: grid;
  grid-template-columns: 1fr 1fr 1fr 2fr 1fr;
  background: whitesmoke;
  border-radius: 6px;
  gap: 5px;
  padding: 10px 14px;
  border: 2px solid black;
  min-height: 130px;
`;

export const StyledRowCard = styled.div`
  div:first-child {
    font-weight: bold;
  }
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 15px;
`;
export const StyledActionCard = styled.div`
  display: flex;
  gap: 10px;
  svg {
    cursor: pointer;
  }
`;
