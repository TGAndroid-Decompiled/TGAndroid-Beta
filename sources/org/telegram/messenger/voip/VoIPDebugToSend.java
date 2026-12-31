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
public class VoIPDebugToSend {
    private final int currentAccount;
    private final HashMap<Long, Data> pending = new HashMap<>();

    public VoIPDebugToSend(int i) {
        this.currentAccount = i;
    }

    public void lambda$done$0(lke lkeVar, k1c k1cVar) {
        if (k1cVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = lkeVar.peer;
        tLMethod.file = k1cVar;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, null);
    }

    public void lambda$done$1(File file, lke lkeVar) {
        le4.I(this.currentAccount).i0(new li9(this, lkeVar, (byte) 28), file.getAbsolutePath());
    }

    public void lambda$done$2(Data data, File file, lke lkeVar) {
        File file2 = new File(data.logPath);
        Typeface typeface = pm.a;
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
                    pm.h3(new gmf(this, file, lkeVar, (byte) 6));
                    return;
                }
            }
        } catch (FileNotFoundException e) {
            qe4.g(e, true);
        } catch (IOException e2) {
            qe4.g(e2, true);
        }
    }

    public void lambda$done$3(final Data data, final lke lkeVar, TLObject tLObject, jxb jxbVar) {
        if (n21.a) {
            qe4.b("Sent debug logs, response = " + tLObject);
        }
        if (loa.d(flb.boolFalse, tLObject) && !TextUtils.isEmpty(data.logPath)) {
            final File file = new File(c50.k(new StringBuilder(), data.logPath, ".gzip"));
            Utilities.g.b(new Runnable() {
                @Override
                public final void run() {
                    VoIPDebugToSend.this.lambda$done$2(data, file, lkeVar);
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
                public final void run(TLObject tLObject3, jxb jxbVar) {
                    VoIPDebugToSend.this.lambda$done$3(remove, tLMethod, tLObject3, jxbVar);
                }
            });
        }
    }

    public void push(long j, long j2, Instance.FinalState finalState, String str) {
        if (TextUtils.isEmpty(finalState.debugLog)) {
            try {
                finalState.debugLog = VoIPService.getStringFromFile(pei.e(String.valueOf(j)));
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
