import { SerializedError } from '@reduxjs/toolkit';
import { FetchBaseQueryError } from '@reduxjs/toolkit/query';
import { IFullError } from '../types';

const errorStatuses = {
  401: '401',
  400: '400',
  404: '404',
  405: '405',
  403: '403',
};

export type TErrorStatuses = typeof errorStatuses;

class ErrorsUtils {
  statusList: TErrorStatuses;

  constructor() {
    this.statusList = errorStatuses;
  }

  throwIfExist(error?: FetchBaseQueryError | SerializedError) {
    if (error) {
      const err = (error as IFullError).data;
      throw new Error(err?.status + '@' + err?.message);
    }
  }

  // eslint-disable-next-line @typescript-eslint/no-explicit-any
  getMsg(error: any) {
    const err = (error?.message ?? '400@something went wrong') as string;
    console.error(error);
    const [status, message] = err.split('@');
    return { status, message };
  }
}

export const errorsUtils = new ErrorsUtils();
