package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class yg3 implements Runnable {
    public final byte a;
    public final eh3 b;

    public yg3(eh3 eh3Var, byte b) {
        this.a = b;
        this.b = eh3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        eh3 eh3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                eh3Var.Z0(false);
                return;
            default:
                Context context2 = eh3Var.getContext();
                k0c k0cVar = eh3Var.H0;
                int i = eh3Var.a;
                long j = eh3Var.h2;
                ArrayList<Long> arrayList = eh3Var.i2.joined_chat_ids;
                zg3 zg3Var = new zg3(eh3Var, (byte) 5);
                Pattern pattern = dk.a;
                LinearLayout i2 = nu9.i(context2, 1);
                de[] deVarArr = new de[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context2);
                String M0 = wi6.M0(2131751915, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = bm.W2(wi6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", qi3.r(i, j)));
                alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.n(i2);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Long l = arrayList.get(i3);
                    i3++;
                    Long l2 = l;
                    de deVar2 = deVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat M02 = pk7.u1(i).M0(l2);
                    TLRPC.ChatFull N0 = pk7.u1(i).N0(longValue);
                    if (M02 == null) {
                        deVar = deVar2;
                    } else {
                        m91 m91Var = new m91(k0cVar, context2, z2);
                        int i4 = size;
                        ((TextView) m91Var.c).setText(qi3.l(M02));
                        TextView textView = (TextView) m91Var.d;
                        if (N0 != null) {
                            context = context2;
                            z = false;
                            charSequence = wi6.G(N0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((mf0) m91Var.b).g(M02, new ad0(M02));
                        m91Var.setBackground(p0c.L0(z));
                        m91Var.setOnClickListener(new xg(deVarArr, zg3Var, longValue, (byte) 1));
                        i2.addView(m91Var, n6f.o(-1, -2));
                        deVar = deVar2;
                        z2 = z;
                        context2 = context;
                        size = i4;
                    }
                }
                de deVar3 = deVar;
                deVarArr[z2 ? 1 : 0] = deVar3;
                deVar3.show();
                return;
        }
    }
}
