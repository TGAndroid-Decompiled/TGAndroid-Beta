package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xg implements View.OnClickListener {
    public final byte a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public xg(Calendar calendar, ns7 ns7Var, wn0 wn0Var, xn0 xn0Var, so0 so0Var, jcd jcdVar) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = ns7Var;
        this.e = wn0Var;
        this.f = xn0Var;
        this.h = so0Var;
        this.d = jcdVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.h;
        Object obj3 = this.c;
        Object obj4 = this.f;
        Object obj5 = this.e;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                ns7 ns7Var = (ns7) callback;
                fj fjVar = (fj) obj5;
                hj hjVar = (hj) obj4;
                Calendar calendar = (Calendar) obj3;
                hk hkVar = (hk) obj2;
                jcd jcdVar = (jcd) obj;
                boolean g = jk.g(null, null, 0L, 0L, 0, ns7Var, fjVar, hjVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, ns7Var.getValue());
                calendar.set(11, fjVar.getValue());
                calendar.set(12, hjVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                hkVar.y((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((my0) jcdVar.b).y0.run();
                return;
            case 1:
                ns7 ns7Var2 = (ns7) callback;
                oj ojVar = (oj) obj5;
                pj pjVar = (pj) obj4;
                Calendar calendar2 = (Calendar) obj3;
                sz9 sz9Var = (sz9) obj2;
                jcd jcdVar2 = (jcd) obj;
                boolean g2 = jk.g(null, null, 0L, 0L, 0, ns7Var2, ojVar, pjVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, ns7Var2.getValue());
                calendar2.set(11, ojVar.getValue());
                calendar2.set(12, pjVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                ((boolean[]) sz9Var.c)[0] = true;
                ((v2a) sz9Var.b).c(Integer.valueOf((int) (calendar2.getTimeInMillis() / 1000)));
                ((my0) jcdVar2.b).y0.run();
                return;
            case 2:
                ns7 ns7Var3 = (ns7) callback;
                ns7 ns7Var4 = (ns7) obj5;
                ns7 ns7Var5 = (ns7) obj4;
                Calendar calendar3 = (Calendar) obj3;
                jk.b(ns7Var3, ns7Var4, ns7Var5);
                calendar3.set(1, ns7Var5.getValue());
                calendar3.set(2, ns7Var4.getValue());
                calendar3.set(5, ns7Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((hh7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((my0) ((jcd) obj).b).y0.run();
                return;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((ns7) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((wn0) obj5).getValue());
                calendar4.set(12, ((xn0) obj4).getValue() * 5);
                ((so0) obj2).y((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((my0) ((jcd) obj).b).y0.run();
                return;
            case 4:
                p7b p7bVar = (p7b) callback;
                int[] iArr = (int[]) obj5;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) obj;
                int i = iArr[0];
                if (i != 1) {
                    if (i == 0) {
                        iArr[0] = 1;
                        TLRPC.TL_stickers_suggestShortName tL_stickers_suggestShortName = new TLRPC.TL_stickers_suggestShortName();
                        String obj6 = editTextBoldCursor.getText().toString();
                        p7bVar.l2 = obj6;
                        tL_stickers_suggestShortName.title = obj6;
                        ConnectionsManager.getInstance(p7bVar.a).sendRequest(tL_stickers_suggestShortName, new io0(p7bVar, editTextBoldCursor, textView, textView2, iArr, (byte) 18));
                        return;
                    } else if (i == 2) {
                        iArr[0] = 3;
                        if (!p7bVar.k2) {
                            hm.z3(editTextBoldCursor);
                            try {
                                editTextBoldCursor.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        }
                        hm.t1(editTextBoldCursor);
                        jaa B = jaa.B(p7bVar.a);
                        String str = p7bVar.l2;
                        String str2 = p7bVar.i2;
                        String str3 = p7bVar.U1;
                        ArrayList arrayList = p7bVar.S1;
                        a7b a7bVar = new a7b(p7bVar);
                        if (B.G.get(str2) != null) {
                            a7bVar.a(null);
                        } else {
                            new Thread(new cb7((Object) B, str, (Object) str2, (Object) str3, (Object) arrayList, (Object) a7bVar, (byte) 27)).start();
                        }
                        alertDialog$Builder.a.M0.run();
                        p7bVar.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                my0 my0Var = (my0) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                rc0 rc0Var = (rc0) obj2;
                df0 df0Var = (df0) obj;
                bw5 G = bw5.G(my0Var.c, my0Var.J0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    TLRPC.User f = aec.h(intValue).f();
                    if (f != null) {
                        if (iArr2[0] == intValue) {
                            z = true;
                        } else {
                            z = false;
                        }
                        G.d(intValue, z, new epc(iArr2, intValue, rc0Var, f, df0Var));
                    }
                }
                G.t = false;
                G.e0 = true;
                G.s = (short) 0;
                G.i = (byte) 3;
                G.b0(-hm.L(8.0f), -hm.L(8.0f));
                G.a0();
                return;
        }
    }

    public xg(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = callback;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.h = obj4;
        this.d = obj5;
    }
}
