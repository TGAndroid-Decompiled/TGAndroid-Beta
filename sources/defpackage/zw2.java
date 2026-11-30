package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class zw2 extends LinearLayout {
    public final de0 a;
    public final qoa b;
    public final kqb c;
    public TLRPC.StickerSetCovered d;

    public zw2(Context context, kqb kqbVar) {
        super(context);
        this.c = kqbVar;
        de0 de0Var = new de0(context);
        this.a = de0Var;
        qoa qoaVar = new qoa(context);
        this.b = qoaVar;
        qoaVar.setTextSize(16);
        qoaVar.setTextColor(-1);
        setOrientation(0);
        addView(de0Var, que.t(24, 24, 17, 17, 0, 17, 0));
        addView(qoaVar, que.t(-2, -2, 17, 0, 0, 12, 0));
    }
}
