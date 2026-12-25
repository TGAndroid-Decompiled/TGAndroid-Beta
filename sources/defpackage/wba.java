package defpackage;

import android.view.View;
public final class wba implements View.OnClickListener {
    public final byte a;
    public final bca b;

    public wba(bca bcaVar, byte b) {
        this.a = b;
        this.b = bcaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bca bcaVar = this.b;
        switch (b) {
            case 0:
                bcaVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                bcaVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
