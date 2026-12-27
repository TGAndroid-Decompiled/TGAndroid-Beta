package org.telegram.messenger.voip;

import android.graphics.Typeface;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.zip.GZIPOutputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.Instance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class VoIPDebugToSend {
    private final int currentAccount;
    private final HashMap<Long, Data> pending = new HashMap<>();

    public VoIPDebugToSend(int i) {
        this.currentAccount = i;
    }

    public void lambda$done$0(pgd pgdVar, TLRPC.InputFile inputFile) {
        if (inputFile == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = pgdVar.peer;
        tLMethod.file = inputFile;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, null);
    }

    public void lambda$done$1(File file, pgd pgdVar) {
        hk4.I(this.currentAccount).i0(new pu9(this, pgdVar, (byte) 28), file.getAbsolutePath());
    }

    public void lambda$done$2(Data data, File file, pgd pgdVar) {
        File file2 = new File(data.logPath);
        Typeface typeface = an.a;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
            byte[] bArr = new byte[8192];
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read != -1) {
                    gZIPOutputStream.write(bArr, 0, read);
                } else {
                    gZIPOutputStream.close();
                    bufferedInputStream.close();
                    an.h3(new yle(this, file, pgdVar, (byte) 5));
                    return;
                }
            }
        } catch (FileNotFoundException e) {
            mk4.g(e, true);
        } catch (IOException e2) {
            mk4.g(e2, true);
        }
    }

    public void lambda$done$3(final Data data, final pgd pgdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (a41.a) {
            mk4.b("Sent debug logs, response = " + tLObject);
        }
        if ((tLObject instanceof TLRPC.TL_boolFalse) && !TextUtils.isEmpty(data.logPath)) {
            final File file = new File(w50.k(new StringBuilder(), data.logPath, ".gzip"));
            Utilities.g.b(new Runnable() {
                @Override
                public final void run() {
                    VoIPDebugToSend.this.lambda$done$2(data, file, pgdVar);
                }
            });
        }
    }

    public void done(long j, boolean z) {
        final Data remove = this.pending.remove(Long.valueOf(j));
        if (remove != null && z) {
            final ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.debug = tLObject;
            tLObject.data = remove.state.debugLog;
            ?? tLObject2 = new TLObject();
            tLMethod.peer = tLObject2;
            tLObject2.access_hash = remove.access_hash;
            tLObject2.id = remove.callId;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error) {
                    VoIPDebugToSend.this.lambda$done$3(remove, tLMethod, tLObject3, tL_error);
                }
            });
        }
    }

    public void push(long j, long j2, Instance.FinalState finalState, String str) {
        if (TextUtils.isEmpty(finalState.debugLog)) {
            try {
                finalState.debugLog = VoIPService.getStringFromFile(lre.e(String.valueOf(j)));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Data data = new Data(this, 0);
        data.callId = j;
        data.access_hash = j2;
        data.state = finalState;
        data.logPath = str;
        this.pending.put(Long.valueOf(j), data);
    }

    public final class Data {
        long access_hash;
        long callId;
        String logPath;
        Instance.FinalState state;

        private Data() {
            VoIPDebugToSend.this = r1;
        }

        public Data(VoIPDebugToSend voIPDebugToSend, int i) {
            this();
        }
    }
}
