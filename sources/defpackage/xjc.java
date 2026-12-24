package defpackage;

import android.view.View;
public final class xjc implements View.OnClickListener {
    public final qkc a;

    public xjc(qkc qkcVar) {
        this.a = qkcVar;
    }

    @Override
    public final void onClick(View view) {
        qkc qkcVar = this.a;
        if (qkcVar.Q) {
            el.g0(qkcVar, -qkcVar.a, null, qkcVar.e(), null, false, qkcVar.N, new ei1(this, (byte) 7), qkcVar.getResourceProvider());
            return;
        }
        qkcVar.getMessagesController().k(qkcVar.a, qkcVar.getUserConfig().f(), null, qkcVar, false, new nx4(qkcVar, (byte) 3), new sjc(qkcVar));
        j38.e().k(j38.R4, new Object[0]);
        qkcVar.a1(false);
    }
}
