package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
public final class EncryptedFileDataSource extends mi0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    public static class EncryptedFileDataSourceException extends IOException {
        public EncryptedFileDataSourceException(Throwable th) {
            super(th);
        }
    }

    @Deprecated
    public EncryptedFileDataSource(snc sncVar) {
        this();
        if (sncVar != null) {
            addTransferListener(sncVar);
        }
    }

    @Override
    public void close() {
        try {
            this.fileInputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (this.opened) {
            this.opened = false;
            transferEnded();
        }
        this.fileInputStream = null;
        this.uri = null;
    }

    @Override
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override
    public Uri getUri() {
        return this.uri;
    }

    @Override
    public long open(sc3 sc3Var) {
        this.uri = sc3Var.a;
        File file = new File(sc3Var.a.getPath());
        String name = file.getName();
        Pattern pattern = ok4.M;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), rl4.q(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(sc3Var.e);
        int length = (int) file.length();
        transferInitializing(sc3Var);
        long j = sc3Var.e;
        long j2 = length;
        if (j <= j2) {
            int i = (int) (j2 - j);
            this.bytesRemaining = i;
            long j3 = sc3Var.f;
            if (j3 != -1) {
                this.bytesRemaining = (int) Math.min(i, j3);
            }
            this.opened = true;
            transferStarted(sc3Var);
            long j4 = sc3Var.f;
            if (j4 != -1) {
                return j4;
            }
            return this.bytesRemaining;
        }
        throw new pc3(2008);
    }

    @Override
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.bytesRemaining;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        try {
            this.fileInputStream.read(bArr, i, min);
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.bytesRemaining -= min;
        bytesTransferred(min);
        return min;
    }

    public EncryptedFileDataSource() {
        super(false);
    }
}
