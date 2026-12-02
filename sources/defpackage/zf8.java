package defpackage;

import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ProfileActivity;
public final class zf8 implements md, kic, rsa, OnCompleteListener, qf3, pic, wx4, Vector.TLDeserializer, NativeInstance.AudioLevelsCallback, ia4 {
    public final byte a;

    public zf8(byte b) {
        this.a = b;
    }

    public static void d() {
        throw new IllegalArgumentException();
    }

    public static void h(Object obj, Object obj2, String str) {
        throw new RuntimeException(str + obj + obj2);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_iv.RichText.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    @Override
    public final fa4[] f(Uri uri, Map map) {
        return new fa4[]{new he3()};
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return f5b.b1(false, pf6.H(',', "Stars", num2.intValue()), 0.66f, null);
        }
        return pf6.E(num2.intValue(), ',');
    }

    @Override
    public final void i(f29 f29Var) {
        f29Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object j(Object obj) {
        Integer num = (Integer) obj;
        int i = xi9.b2;
        return 0;
    }

    @Override
    public final void k(int i) {
        mka.W0 = i;
        mka.x();
    }

    @Override
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 0:
                pdVar.dismiss();
                return;
            case 1:
                pdVar.dismiss();
                return;
            case 2:
            case 3:
            case 6:
            default:
                pdVar.dismiss();
                return;
            case 4:
                RectF rectF = ProfileActivity.Z6;
                pdVar.dismiss();
                return;
            case 5:
                pdVar.dismiss();
                return;
            case 7:
                pdVar.dismiss();
                return;
        }
    }

    @Override
    public final void onComplete(Task task) {
        mka.i = SystemClock.elapsedRealtime();
        if (!task.isSuccessful()) {
            if (d21.a) {
                ve4.b("Failed to get regid");
            }
            mka.g = "__FIREBASE_FAILED__";
            PushListenerController.sendRegistrationToServer(2, null);
            return;
        }
        String str = (String) task.getResult();
        if (!TextUtils.isEmpty(str)) {
            PushListenerController.sendRegistrationToServer(2, str);
        }
    }

    public zf8(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void p() {
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
    }
}
