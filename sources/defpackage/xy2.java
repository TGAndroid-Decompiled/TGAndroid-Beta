package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class xy2 extends LinearLayout {
    public final lf0 a;
    public final qua b;
    public final iwb c;
    public TLRPC.StickerSetCovered d;

    public xy2(Context context, iwb iwbVar) {
        super(context);
        this.c = iwbVar;
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        qua quaVar = new qua(context);
        this.b = quaVar;
        quaVar.setTextSize(16);
        quaVar.setTextColor(-1);
        setOrientation(0);
        addView(lf0Var, k1f.t(24, 24, 17, 17, 0, 17, 0));
        addView(quaVar, k1f.t(-2, -2, 17, 0, 0, 12, 0));
    }
}
