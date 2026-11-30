package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;
public final class w7b implements lgc, mgc {
    public final StickersActivity a;

    @Override
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (accVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.q0((l7b) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.k0((acc) obj, (View) obj2);
    }
}
