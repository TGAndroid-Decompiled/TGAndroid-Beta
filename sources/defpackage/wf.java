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

    public wf(Calendar calendar, lu7 lu7Var, hn0 hn0Var, in0 in0Var, do0 do0Var, oed oedVar) {
        this.a = (byte) 3;
        this.c = calendar;
        this.b = lu7Var;
        this.e = hn0Var;
        this.f = in0Var;
        this.h = do0Var;
        this.d = oedVar;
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
                lu7 lu7Var = (lu7) callback;
                ei eiVar = (ei) obj5;
                gi giVar = (gi) obj4;
                Calendar calendar = (Calendar) obj3;
                gj gjVar = (gj) obj2;
                oed oedVar = (oed) obj;
                boolean g = ij.g(null, null, 0L, 0L, 0, lu7Var, eiVar, giVar);
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.add(6, lu7Var.getValue());
                calendar.set(11, eiVar.getValue());
                calendar.set(12, giVar.getValue());
                if (g) {
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                }
                gjVar.y((int) (calendar.getTimeInMillis() / 1000), 0, true);
                ((yx0) oedVar.a).w0.run();
                return;
            case 1:
                lu7 lu7Var2 = (lu7) callback;
                ni niVar = (ni) obj5;
                oi oiVar = (oi) obj4;
                Calendar calendar2 = (Calendar) obj3;
                q1a q1aVar = (q1a) obj2;
                oed oedVar2 = (oed) obj;
                boolean g2 = ij.g(null, null, 0L, 0L, 0, lu7Var2, niVar, oiVar);
                calendar2.setTimeInMillis(System.currentTimeMillis());
                calendar2.add(6, lu7Var2.getValue());
                calendar2.set(11, niVar.getValue());
                calendar2.set(12, oiVar.getValue());
                if (g2) {
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                }
                ((boolean[]) q1aVar.c)[0] = true;
                ((t4a) q1aVar.b).c(Integer.valueOf((int) (calendar2.getTimeInMillis() / 1000)));
                ((yx0) oedVar2.a).w0.run();
                return;
            case 2:
                lu7 lu7Var3 = (lu7) callback;
                lu7 lu7Var4 = (lu7) obj5;
                lu7 lu7Var5 = (lu7) obj4;
                Calendar calendar3 = (Calendar) obj3;
                ij.b(lu7Var3, lu7Var4, lu7Var5);
                calendar3.set(1, lu7Var5.getValue());
                calendar3.set(2, lu7Var4.getValue());
                calendar3.set(5, lu7Var3.getValue());
                calendar3.set(12, 0);
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                ((oi7) obj2).a((int) (calendar3.getTimeInMillis() / 1000));
                ((yx0) ((oed) obj).a).w0.run();
                return;
            case 3:
                Calendar calendar4 = (Calendar) obj3;
                calendar4.setTimeInMillis((((lu7) callback).getValue() * 86400000) + System.currentTimeMillis());
                calendar4.set(11, ((hn0) obj5).getValue());
                calendar4.set(12, ((in0) obj4).getValue() * 5);
                ((do0) obj2).y((int) (calendar4.getTimeInMillis() / 1000), 0, true);
                ((yx0) ((oed) obj).a).w0.run();
                return;
            case 4:
                q9b q9bVar = (q9b) callback;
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
                        q9bVar.h2 = obj6;
                        tL_stickers_suggestShortName.title = obj6;
                        ConnectionsManager.getInstance(q9bVar.a).sendRequest(tL_stickers_suggestShortName, new tn0(q9bVar, editTextBoldCursor, textView, textView2, iArr, (byte) 19));
                        return;
                    } else if (i == 2) {
                        iArr[0] = 3;
                        if (!q9bVar.g2) {
                            gl.A3(editTextBoldCursor);
                            try {
                                editTextBoldCursor.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                        }
                        gl.u1(editTextBoldCursor);
                        kca B = kca.B(q9bVar.a);
                        String str = q9bVar.h2;
                        String str2 = q9bVar.e2;
                        String str3 = q9bVar.Q1;
                        ArrayList arrayList = q9bVar.O1;
                        b9b b9bVar = new b9b(q9bVar);
                        if (B.G.get(str2) != null) {
                            b9bVar.a(null);
                        } else {
                            new Thread(new j6a(B, str, str2, str3, arrayList, b9bVar, (byte) 1)).start();
                        }
                        alertDialog$Builder.a.M0.run();
                        q9bVar.dismiss();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                yx0 yx0Var = (yx0) callback;
                ArrayList arrayList2 = (ArrayList) obj4;
                int[] iArr2 = (int[]) obj3;
                bc0 bc0Var = (bc0) obj2;
                ne0 ne0Var = (ne0) obj;
                hx5 I = hx5.I(yx0Var.c, yx0Var.H0, (FrameLayout) obj5);
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList2.get(i2);
                    i2++;
                    int intValue = ((Integer) obj7).intValue();
                    TLRPC.User f = yfc.h(intValue).f();
                    if (f != null) {
                        if (iArr2[0] == intValue) {
                            z = true;
                        } else {
                            z = false;
                        }
                        I.d(intValue, z, new frc(iArr2, intValue, bc0Var, f, ne0Var));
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
