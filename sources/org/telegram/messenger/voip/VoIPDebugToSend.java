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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_saveCallDebug;
import org.telegram.tlgen.TLMethod_phone_saveCallLog;
public class VoIPDebugToSend {
    private final int currentAccount;
    private final HashMap<Long, Data> pending = new HashMap<>();

    public VoIPDebugToSend(int i) {
        this.currentAccount = i;
    }

    public void lambda$done$0(TLMethod_phone_saveCallDebug tLMethod_phone_saveCallDebug, TLRPC.InputFile inputFile) {
        if (inputFile == null) {
            return;
        }
        TLMethod_phone_saveCallLog tLMethod_phone_saveCallLog = new TLMethod_phone_saveCallLog();
        tLMethod_phone_saveCallLog.peer = tLMethod_phone_saveCallDebug.peer;
        tLMethod_phone_saveCallLog.file = inputFile;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_phone_saveCallLog, null);
    }

    public void lambda$done$1(File file, TLMethod_phone_saveCallDebug tLMethod_phone_saveCallDebug) {
        mk4.I(this.currentAccount).i0(new ut9(this, tLMethod_phone_saveCallDebug, (byte) 28), file.getAbsolutePath());
    }

    public void lambda$done$2(Data data, File file, TLMethod_phone_saveCallDebug tLMethod_phone_saveCallDebug) {
        File file2 = new File(data.logPath);
        Typeface typeface = cn.a;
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
                    cn.g3(new l1d(this, file, tLMethod_phone_saveCallDebug, (byte) 4));
                    return;
                }
            }
        } catch (FileNotFoundException e) {
            rk4.g(e, true);
        } catch (IOException e2) {
            rk4.g(e2, true);
        }
    }

    public void lambda$done$3(final Data data, final TLMethod_phone_saveCallDebug tLMethod_phone_saveCallDebug, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (e41.a) {
            rk4.b("Sent debug logs, response = " + tLObject);
        }
        if ((tLObject instanceof TLRPC.TL_boolFalse) && !TextUtils.isEmpty(data.logPath)) {
            final File file = new File(y50.k(new StringBuilder(), data.logPath, ".gzip"));
            Utilities.g.b(new Runnable() {
                @Override
                public final void run() {
                    VoIPDebugToSend.this.lambda$done$2(data, file, tLMethod_phone_saveCallDebug);
                }
            });
        }
    }

    public void done(long j, boolean z) {
        final Data remove = this.pending.remove(Long.valueOf(j));
        if (remove != null && z) {
            final TLMethod_phone_saveCallDebug tLMethod_phone_saveCallDebug = new TLMethod_phone_saveCallDebug();
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_phone_saveCallDebug.debug = tL_dataJSON;
            tL_dataJSON.data = remove.state.debugLog;
            TLRPC.TL_inputPhoneCall tL_inputPhoneCall = new TLRPC.TL_inputPhoneCall();
            tLMethod_phone_saveCallDebug.peer = tL_inputPhoneCall;
            tL_inputPhoneCall.access_hash = remove.access_hash;
            tL_inputPhoneCall.id = remove.callId;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_phone_saveCallDebug, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    VoIPDebugToSend.this.lambda$done$3(remove, tLMethod_phone_saveCallDebug, tLObject, tL_error);
                }
            });
        }
    }

    public void push(long j, long j2, Instance.FinalState finalState, String str) {
        if (TextUtils.isEmpty(finalState.debugLog)) {
            try {
                finalState.debugLog = VoIPService.getStringFromFile(t6d.e(String.valueOf(j)));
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
