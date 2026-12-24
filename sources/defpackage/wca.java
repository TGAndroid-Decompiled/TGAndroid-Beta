package defpackage;

import android.view.View;
public final class wca implements View.OnClickListener {
    public final byte a;
    public final bda b;

    public wca(bda bdaVar, byte b) {
        this.a = b;
        this.b = bdaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bda bdaVar = this.b;
        switch (b) {
            case 0:
                bdaVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            default:
                bdaVar.f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
        }
    }
}
