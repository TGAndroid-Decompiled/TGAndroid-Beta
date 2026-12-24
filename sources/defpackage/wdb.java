package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;
public final class wdb extends tdb {
    public final boolean c;
    public final ImageReceiver d;

    public wdb(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        djb.m1(imageReceiver, stargiftattributemodel.document, 160);
    }

    @Override
    public final void a() {
        if (this.c) {
            this.d.J();
        }
    }

    @Override
    public final boolean b() {
        if (this.d.x() != null) {
            return true;
        }
        return false;
    }

    public wdb(yg0 yg0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = yg0Var.getImageReceiver();
    }
}
