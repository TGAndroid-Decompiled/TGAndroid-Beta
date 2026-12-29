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

    public void lambda$done$0(kbe kbeVar, g6c g6cVar) {
        if (g6cVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = kbeVar.peer;
        tLMethod.file = g6cVar;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, null);
    }

    public void lambda$done$1(File file, kbe kbeVar) {
        pg4.I(this.currentAccount).i0(new yn9(this, kbeVar, (byte) 28), file.getAbsolutePath());
    }

    public void lambda$done$2(Data data, File file, kbe kbeVar) {
        File file2 = new File(data.logPath);
        Typeface typeface = nm.a;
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
                    nm.h3(new def(this, file, kbeVar, (byte) 6));
                    return;
                }
            }
        } catch (FileNotFoundException e) {
            ug4.g(e, true);
        } catch (IOException e2) {
            ug4.g(e2, true);
        }
    }

    public void lambda$done$3(final Data data, final kbe kbeVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (z21.a) {
            ug4.b("Sent debug logs, response = " + tLObject);
        }
        if (mob.d(psb.boolFalse, tLObject) && !TextUtils.isEmpty(data.logPath)) {
            final File file = new File(h50.k(new StringBuilder(), data.logPath, ".gzip"));
            Utilities.g.b(new Runnable() {
                @Override
                public final void run() {
                    VoIPDebugToSend.this.lambda$done$2(data, file, kbeVar);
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
                finalState.debugLog = VoIPService.getStringFromFile(ulf.e(String.valueOf(j)));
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
