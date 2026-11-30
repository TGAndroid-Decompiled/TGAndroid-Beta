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
public final class wf implements View.OnClickListener {
    public final byte a;
    public final KeyEvent.Callback b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public wf(Calendar calendar, cs7 cs7Var, wm0 wm0Var, xm0 xm0Var, sn0 sn0Var, wbd wbdVar) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = cs7Var;
        this.e = wm0Var;
        this.f = xm0Var;
        this.h = sn0Var;
        this.d = wbdVar;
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
                cs7 cs7Var = (cs7) callback;
                ei eiVar = (ei) obj5;
                gi giVar = (gi) obj4;
                Calendar calendar = (Calendar) obj3;
                gj gjVar = (gj) obj2;
                wbd wbdVar = (wbd) obj;
                boolean g = ij.g(null, null, 0L, 0L, 0, cs7Var, eiVar, giVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, cs7Var.getValue());
                calendar.set(11, eiVar.getValue());
                calendar.set(12, giVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                gjVar.y((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((nx0) wbdVar.b).y0.run();
                return;
            case 1:
                cs7 cs7Var2 = (cs7) callback;
                ni niVar = (ni) obj5;
                oi oiVar = (oi) obj4;
                Calendar calendar2 = (Calendar) obj3;
                kz9 kz9Var = (kz9) obj2;
                wbd wbdVar2 = (wbd) obj;
                boolean g2 = ij.g(null, null, 0L, 0L, 0, cs7Var2, niVar, oiVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, cs7Var2.getValue());
                calendar2.set(11, niVar.getValue());
                calendar2.set(12, oiVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                ((boolean[]) kz9Var.c)[0] = true;
                ((n2a) kz9Var.b).c(Integer.valueOf((int) (calendar2.getTimeInMillis() / 1000)));
                ((nx0) wbdVar2.b).y0.run();
                return;
            case 2:
                cs7 cs7Var3 = (cs7) callback;
                cs7 cs7Var4 = (cs7) obj5;
                cs7 cs7Var5 = (cs7) obj4;
                Calendar calendar3 = (Calendar) obj3;
                ij.b(cs7Var3, cs7Var4, cs7Var5);
                calendar3.set(1, cs7Var5.getValue());
                calendar3.set(2, cs7Var4.getValue());
                calendar3.set(5, cs7Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((lg7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((nx0) ((wbd) obj).b).y0.run();
                return;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((cs7) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((wm0) obj5).getValue());
                calendar4.set(12, ((xm0) obj4).getValue() * 5);
                ((sn0) obj2).y((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((nx0) ((wbd) obj).b).y0.run();
                return;
            case 4:
                i7b i7bVar = (i7b) callback;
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
                        i7bVar.l2 = obj6;
                        tL_stickers_suggestShortName.title = obj6;
                        ConnectionsManager.getInstance(i7bVar.a).sendRequest(tL_stickers_suggestShortName, new in0(i7bVar, editTextBoldCursor, textView, textView2, iArr, (byte) 19));
                        return;
                    } else if (i == 2) {
                        iArr[0] = 3;
                        if (!i7bVar.k2) {
                            gl.A3(editTextBoldCursor);
                            try {
                                editTextBoldCursor.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        }
                        gl.u1(editTextBoldCursor);
                        eaa B = eaa.B(i7bVar.a);
                        String str = i7bVar.l2;
                        String str2 = i7bVar.i2;
                        String str3 = i7bVar.U1;
                        ArrayList arrayList = i7bVar.S1;
                        t6b t6bVar = new t6b(i7bVar);
                        if (B.G.get(str2) != null) {
                            t6bVar.a(null);
                        } else {
                            new Thread(new ga7((Object) B, str, (Object) str2, (Object) str3, (Object) arrayList, (Object) t6bVar, (byte) 29)).start();
                        }
                        alertDialog$Builder.a.M0.run();
                        i7bVar.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                nx0 nx0Var = (nx0) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                rb0 rb0Var = (rb0) obj2;
                de0 de0Var = (de0) obj;
                gv5 I = gv5.I(nx0Var.c, nx0Var.J0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    TLRPC.User f = pdc.h(intValue).f();
                    if (f != null) {
                        if (iArr2[0] == intValue) {
                            z = true;
                        } else {
                            z = false;
                        }
                        I.d(intValue, z, new fzc(iArr2, intValue, rb0Var, f, de0Var));
                    }
                }
                I.t = false;
                I.j0 = true;
                I.s = (short) 0;
                I.i = (byte) 3;
                I.d0(-gl.M(8.0f), -gl.M(8.0f));
                I.c0();
                return;
        }
    }

    public wf(KeyEvent.Callback callback, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = callback;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.h = obj4;
        this.d = obj5;
    }
}
