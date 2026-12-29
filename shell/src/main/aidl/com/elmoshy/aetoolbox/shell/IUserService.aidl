package com.elmoshy.aetoolbox.shell;

import android.os.ParcelFileDescriptor;
import com.elmoshy.aetoolbox.shell.ShellResult;

interface IUserService {
    void destroy() = 16777114;
    void exit() = 1;
    ShellResult exec(String command, int timeoutMs) = 2;
    ShellResult execWithInput(String command, in ParcelFileDescriptor input, int timeoutMs) = 3;
    ParcelFileDescriptor openRead(String path) = 4;
    ParcelFileDescriptor openWrite(String path, boolean append) = 5;
    int uid() = 6;
    boolean isRoot() = 7;
}
