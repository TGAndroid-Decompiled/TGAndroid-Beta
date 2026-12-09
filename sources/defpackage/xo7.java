package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;
public final class xo7 extends s46 implements dv4 {
    public final byte b;
    public final ap7 c;

    public xo7(ap7 ap7Var, byte b) {
        super(0);
        this.b = b;
        this.c = ap7Var;
    }

    @Override
    public final Object invoke() {
        ParcelFileDescriptor parcelFileDescriptor;
        byte b = this.b;
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                System.loadLibrary("datastore_shared_counter");
                String str = ap7Var.e;
                File file = new File(ap7Var.b.getAbsolutePath() + str);
                ap7.f(file);
                try {
                    parcelFileDescriptor = ParcelFileDescriptor.open(file, 939524096);
                    try {
                        int fd = parcelFileDescriptor.getFd();
                        NativeSharedCounter nativeSharedCounter = cna.b;
                        if (nativeSharedCounter.nativeTruncateFile(fd) == 0) {
                            long nativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                            if (nativeCreateSharedCounter >= 0) {
                                cna cnaVar = new cna(nativeCreateSharedCounter);
                                parcelFileDescriptor.close();
                                return cnaVar;
                            }
                            throw new IOException("Failed to mmap counter file");
                        }
                        throw new IOException("Failed to truncate counter file");
                    } catch (Throwable th) {
                        th = th;
                        if (parcelFileDescriptor != null) {
                            parcelFileDescriptor.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    parcelFileDescriptor = null;
                }
            default:
                String str2 = ap7Var.d;
                File file2 = new File(ap7Var.b.getAbsolutePath() + str2);
                ap7.f(file2);
                return file2;
        }
    }
}
