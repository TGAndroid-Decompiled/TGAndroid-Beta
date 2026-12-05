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
public final class zv9 implements aw9, NativeInstance.AudioLevelsCallback, ha4, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, sy9, kv2, nd, gwb, hwb, bta, cta, Continuation, fy4 {
    public final byte a;

    public static ApplicationExitInfo b(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static void c(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    @Override
    public final void a(int i) {
        tv9 tv9Var;
        switch (this.a) {
            case 0:
                aqd.e.b(sv9.values()[i]);
                return;
            case 1:
                m64 m64Var = aqd.f;
                if (i == 0) {
                    tv9Var = tv9.FPS_30;
                } else {
                    tv9Var = tv9.FPS_60;
                }
                m64Var.b(tv9Var);
                return;
            default:
                ov5 ov5Var = aqd.g;
                int i2 = bw9.d[i];
                synchronized (ov5Var) {
                    ov5Var.b = i2;
                    ov5Var.a = true;
                    tia.a.edit().putInt("round_video_video_bitrate", i2).apply();
                }
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((nz9) obj).b.release();
    }

    @Override
    public final Object apply(Object obj) {
        byte[] decode;
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                z17 a = rb0.a();
                a.o0(rawQuery.getString(1));
                a.d = ht8.b(rawQuery.getInt(2));
                String string = rawQuery.getString(3);
                if (string == null) {
                    decode = null;
                } else {
                    decode = Base64.decode(string, 0);
                }
                a.c = decode;
                arrayList.add(a.v());
            }
            return arrayList;
        } finally {
            rawQuery.close();
        }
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
            case 5:
                lambda$getParameters$0 = RtpReceiver.lambda$getParameters$0(j);
                return lambda$getParameters$0;
            case 6:
                lambda$id$1 = RtpReceiver.lambda$id$1(j);
                return lambda$id$1;
            case 7:
                lambda$id$6 = RtpSender.lambda$id$6(j);
                return lambda$id$6;
            case 8:
                lambda$getParameters$5 = RtpSender.lambda$getParameters$5(j);
                return lambda$getParameters$5;
            case 9:
                lambda$getStreams$3 = RtpSender.lambda$getStreams$3(j);
                return lambda$getStreams$3;
            case 10:
                lambda$getCurrentDirection$4 = RtpTransceiver.lambda$getCurrentDirection$4(j);
                return lambda$getCurrentDirection$4;
            case 11:
            case 14:
            default:
                lambda$getMediaType$0 = RtpTransceiver.lambda$getMediaType$0(j);
                return lambda$getMediaType$0;
            case 12:
                lambda$getMid$1 = RtpTransceiver.lambda$getMid$1(j);
                return lambda$getMid$1;
            case 13:
                lambda$isStopped$2 = RtpTransceiver.lambda$isStopped$2(j);
                return lambda$isStopped$2;
            case 15:
                lambda$getDirection$3 = RtpTransceiver.lambda$getDirection$3(j);
                return lambda$getDirection$3;
        }
    }

    @Override
    public final void d(Object obj, float f) {
        wea weaVar = (wea) obj;
        weaVar.n = f;
        weaVar.invalidate();
    }

    @Override
    public final void e(int i, View view) {
        int i2 = d4a.x;
        ((d4a) view).setTextColor(i);
    }

    @Override
    public final int f(View view) {
        return ((d4a) view).w;
    }

    @Override
    public final ea4[] g(Uri uri, Map map) {
        return new ea4[]{new he3()};
    }

    @Override
    public final float get(Object obj) {
        return ((wea) obj).n;
    }

    @Override
    public final Object m(Object obj) {
        Integer num = (Integer) obj;
        int i = fla.P2;
        return 0;
    }

    @Override
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 21:
                qdVar.dismiss();
                return;
            default:
                qdVar.dismiss();
                return;
        }
    }

    @Override
    public final void run(long j) {
        switch (this.a) {
            case 11:
                RtpTransceiver.lambda$stop$6(j);
                return;
            case 14:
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
            b90 b90Var = (b90) task.getResult();
            aje ajeVar = aje.b;
            ajeVar.h("Crashlytics report successfully enqueued to DataTransport: " + b90Var.b);
            File file = b90Var.c;
            if (file.delete()) {
                ajeVar.h("Deleted report file: " + file.getPath());
            } else {
                ajeVar.l("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public zv9(byte b) {
        this.a = b;
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }
}
