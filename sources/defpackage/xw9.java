package defpackage;

import android.app.ApplicationExitInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.voip.NativeInstance;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
public final class xw9 implements yw9, NativeInstance.AudioLevelsCallback, oa4, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, pz9, sv2, ud, exb, fxb, rn4, fua, gua, Continuation, ny4 {
    public final byte a;

    public static ApplicationExitInfo d(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static void f(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    @Override
    public final void a(int i) {
        rw9 rw9Var;
        switch (this.a) {
            case 0:
                s64 s64Var = qqd.d;
                if (i == 0) {
                    rw9Var = rw9.FPS_30;
                } else {
                    rw9Var = rw9.FPS_60;
                }
                s64Var.b(rw9Var);
                return;
            default:
                vw5 vw5Var = qqd.e;
                int i2 = zw9.d[i];
                synchronized (vw5Var) {
                    vw5Var.b = i2;
                    vw5Var.a = true;
                    sja.a.edit().putInt("round_video_video_bitrate", i2).apply();
                }
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((k0a) obj).b.release();
    }

    @Override
    public final Object apply(Object obj) {
        byte[] decode;
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                x27 a = bc0.a();
                a.m0(rawQuery.getString(1));
                a.d = ku8.b(rawQuery.getInt(2));
                String string = rawQuery.getString(3);
                if (string == null) {
                    decode = null;
                } else {
                    decode = Base64.decode(string, 0);
                }
                a.c = decode;
                arrayList.add(a.u());
            }
            return arrayList;
        } finally {
            rawQuery.close();
        }
    }

    @Override
    public final void b(Object obj, float f) {
        ufa ufaVar = (ufa) obj;
        ufaVar.n = f;
        ufaVar.invalidate();
    }

    @Override
    public final void c(int i, View view) {
        int i2 = z4a.x;
        ((z4a) view).setTextColor(i);
    }

    @Override
    public final Object call(long j) {
        RtpParameters lambda$getParameters$0;
        String lambda$id$1;
        String lambda$id$6;
        RtpParameters lambda$getParameters$5;
        List lambda$getStreams$3;
        RtpTransceiver.RtpTransceiverDirection lambda$getCurrentDirection$4;
        String lambda$getMid$1;
        Boolean lambda$isStopped$2;
        RtpTransceiver.RtpTransceiverDirection lambda$getDirection$3;
        MediaStreamTrack.MediaType lambda$getMediaType$0;
        switch (this.a) {
            case 4:
                lambda$getParameters$0 = RtpReceiver.lambda$getParameters$0(j);
                return lambda$getParameters$0;
            case 5:
                lambda$id$1 = RtpReceiver.lambda$id$1(j);
                return lambda$id$1;
            case 6:
                lambda$id$6 = RtpSender.lambda$id$6(j);
                return lambda$id$6;
            case 7:
                lambda$getParameters$5 = RtpSender.lambda$getParameters$5(j);
                return lambda$getParameters$5;
            case 8:
                lambda$getStreams$3 = RtpSender.lambda$getStreams$3(j);
                return lambda$getStreams$3;
            case 9:
                lambda$getCurrentDirection$4 = RtpTransceiver.lambda$getCurrentDirection$4(j);
                return lambda$getCurrentDirection$4;
            case 10:
            case 13:
            default:
                lambda$getMediaType$0 = RtpTransceiver.lambda$getMediaType$0(j);
                return lambda$getMediaType$0;
            case 11:
                lambda$getMid$1 = RtpTransceiver.lambda$getMid$1(j);
                return lambda$getMid$1;
            case 12:
                lambda$isStopped$2 = RtpTransceiver.lambda$isStopped$2(j);
                return lambda$isStopped$2;
            case 14:
                lambda$getDirection$3 = RtpTransceiver.lambda$getDirection$3(j);
                return lambda$getDirection$3;
        }
    }

    @Override
    public final int e(View view) {
        return ((z4a) view).w;
    }

    @Override
    public final la4[] g(Uri uri, Map map) {
        return new la4[]{new qe3()};
    }

    @Override
    public final float get(Object obj) {
        return ((ufa) obj).n;
    }

    @Override
    public final Object j(Object obj) {
        Integer num = (Integer) obj;
        int i = gma.P2;
        return 0;
    }

    @Override
    public final void p(ce ceVar, int i) {
        switch (this.a) {
            case 20:
                ceVar.dismiss();
                return;
            default:
                ceVar.dismiss();
                return;
        }
    }

    @Override
    public final void run(long j) {
        switch (this.a) {
            case 10:
                RtpTransceiver.lambda$stop$6(j);
                return;
            case 13:
                RtpTransceiver.lambda$stopInternal$8(j);
                return;
            default:
                RtpTransceiver.lambda$stopStandard$9(j);
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            l90 l90Var = (l90) task.getResult();
            rje rjeVar = rje.b;
            rjeVar.g("Crashlytics report successfully enqueued to DataTransport: " + l90Var.b);
            File file = l90Var.c;
            if (file.delete()) {
                rjeVar.g("Deleted report file: " + file.getPath());
            } else {
                rjeVar.l("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public xw9(byte b) {
        this.a = b;
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }

    @Override
    public final boolean run() {
        return true;
    }
}
