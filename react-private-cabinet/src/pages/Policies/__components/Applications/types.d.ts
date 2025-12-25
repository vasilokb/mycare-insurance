export type ApplicationStatus = 'pending' | 'accepted' | 'rejected';

export type ApplicationCardEntity = {
  type: string;
  applicationId: string;
  applicationDate: string;
  status: ApplicationStatus;
  payload: {
    [key: string]: number | string | string[];
  };
};
