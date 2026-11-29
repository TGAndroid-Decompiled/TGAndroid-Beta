package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class wx2 extends LinearLayout {
    public final df0 a;
    public final yoa b;
    public final wqb c;
    public TLRPC.StickerSetCovered d;

    public wx2(Context context, wqb wqbVar) {
        super(context);
        this.c = wqbVar;
        df0 df0Var = new df0(context);
        this.a = df0Var;
        yoa yoaVar = new yoa(context);
        this.b = yoaVar;
        yoaVar.setTextSize(16);
        yoaVar.setTextColor(-1);
        setOrientation(0);
        addView(df0Var, dve.t(24, 24, 17, 17, 0, 17, 0));
        addView(yoaVar, dve.t(-2, -2, 17, 0, 0, 12, 0));
    }
}
