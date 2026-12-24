package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import org.telegram.messenger.PushListenerController;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class ze8 implements NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerRunnable, vd, uy4, wpc, qya, OnCompleteListener, jg3, bqc, kz4, Vector.TLDeserializer, e0a {
    public final byte a;

    public ze8(byte b) {
        this.a = b;
    }

    public static void h() {
        throw new IllegalArgumentException();
    }

    public static void j(Object obj, Object obj2, String str) {
        throw new RuntimeException(str + obj + obj2);
    }

    @Override
    public final void a(int i) {
        a0a a0aVar;
        if (i == 0) {
            a0aVar = a0a.P480;
        } else {
            a0aVar = a0a.P360;
        }
        ewd.b.b(a0aVar);
    }

    @Override
    public final void c(Object obj, sy4 sy4Var, int[] iArr) {
        ArrayList arrayList;
        ei8 ei8Var = (ei8) obj;
        eq eqVar = ei8Var.e;
        if (!eqVar.q(sy4Var, new ai8(ei8Var, (byte) 1)) && ei8Var.d != null) {
            return;
        }
        byte b = ei8Var.E;
        if (b != 1 && b != 2 && b != 10 && ei8Var.F) {
            arrayList = (ArrayList) eqVar.d;
        } else {
            arrayList = (ArrayList) eqVar.e;
        }
        ei8Var.d = arrayList;
        FrameLayout frameLayout = ei8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        bi9 bi9Var = ei8Var.r;
        if (bi9Var != null && bi9Var.getEmptyView() == null) {
            ei8Var.r.setEmptyView(ei8Var.x);
        }
        o82 o82Var = ei8Var.s;
        if (o82Var != null) {
            o82Var.f();
        }
        ei8Var.h = false;
    }

    @Override
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final void dispose(long j) {
        PeerConnectionFactory.lambda$dispose$12(j);
    }

    @Override
    public final void g(x79 x79Var) {
        x79Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return fbb.c1(false, wi6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return wi6.E(num2.intValue(), ',');
    }

    @Override
    public final Object k(Object obj) {
        Integer num = (Integer) obj;
        int i = go9.f2;
        return 0;
    }

    @Override
    public final void l(int i) {
        hqa.Y0 = i;
        hqa.z();
    }

    @Override
    public final void onComplete(Task task) {
        hqa.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (l21.a) {
                zf4.b("Failed to get regid");
            }
            hqa.g = "__FIREBASE_FAILED__";
            PushListenerController.sendRegistrationToServer(2, null);
            return;
        }
        String str = (String) task.getResult();
        if (!TextUtils.isEmpty(str)) {
            PushListenerController.sendRegistrationToServer(2, str);
        }
    }

    @Override
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    @Override
    public final void u(de deVar, int i) {
        switch (this.a) {
            case 2:
                deVar.dismiss();
                return;
            case 3:
                deVar.dismiss();
                return;
            case 4:
            case 8:
            case 9:
            default:
                deVar.dismiss();
                return;
            case 5:
                Drawable[] drawableArr = PhotoViewer.f9;
                return;
            case 6:
                deVar.dismiss();
                return;
            case 7:
                deVar.dismiss();
                return;
            case 10:
                RectF rectF = ProfileActivity.g7;
                deVar.dismiss();
                return;
            case 11:
                deVar.dismiss();
                return;
        }
    }

    public ze8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void p() {
    }
}
