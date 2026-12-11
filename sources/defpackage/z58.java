package defpackage;

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProxyListActivity;
public final class z58 extends d6 {
    public final byte a;
    public final Object b;
    public final e c;

    public z58(e eVar, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        int i4 = 0;
        e eVar = this.c;
        switch (b) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (i == -1) {
                    passcodeActivity.finishFragment();
                    return;
                } else if (i == 1) {
                    passcodeActivity.E = !passcodeActivity.E;
                    am.g3(new m38(this, (c8) obj, (byte) 4), 150L);
                    passcodeActivity.h.setText("");
                    nm2[] nm2VarArr = passcodeActivity.n.f;
                    int length = nm2VarArr.length;
                    while (i4 < length) {
                        nm2VarArr[i4].setText("");
                        i4++;
                    }
                    passcodeActivity.z0();
                    return;
                } else {
                    return;
                }
            default:
                ProxyListActivity proxyListActivity = (ProxyListActivity) eVar;
                ArrayList arrayList = proxyListActivity.F;
                if (i != -1) {
                    if (i != 0) {
                        if (i == 1) {
                            StringBuilder sb = new StringBuilder();
                            int size = arrayList.size();
                            while (i4 < size) {
                                Object obj2 = arrayList.get(i4);
                                i4++;
                                tma tmaVar = (tma) obj2;
                                if (sb.length() > 0) {
                                    sb.append("\n\n");
                                }
                                sb.append(tmaVar.a.e());
                            }
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", sb.toString());
                            if (arrayList.size() > 1) {
                                i3 = 2131745107;
                            } else {
                                i3 = 2131745108;
                            }
                            Intent createChooser = Intent.createChooser(intent, jh6.M0(i3, null));
                            createChooser.setFlags(268435456);
                            ((Context) obj).startActivity(createChooser);
                            t82 t82Var = proxyListActivity.a;
                            if (t82Var != null) {
                                t82Var.F();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(proxyListActivity.getParentActivity());
                    if (arrayList.size() > 1) {
                        i2 = 2131751469;
                    } else {
                        i2 = 2131751470;
                    }
                    String M0 = jh6.M0(i2, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.U = M0;
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    ceVar.S = jh6.M0(2131751468, null);
                    alertDialog$Builder.j(jh6.M0(2131751557, null), new e68(this, (byte) 23));
                    proxyListActivity.showDialog(ceVar);
                    TextView textView = (TextView) ceVar.d(-1);
                    if (textView != null) {
                        hxb.X(textView, jwb.q7, null);
                        return;
                    }
                    return;
                } else if (arrayList.isEmpty()) {
                    proxyListActivity.finishFragment();
                    return;
                } else {
                    proxyListActivity.a.F();
                    return;
                }
        }
    }
}
