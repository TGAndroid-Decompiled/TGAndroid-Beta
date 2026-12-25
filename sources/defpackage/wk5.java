package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class wk5 extends d6 {
    public final LaunchActivity a;
    public final ul5 b;

    public wk5(ul5 ul5Var, LaunchActivity launchActivity) {
        this.b = ul5Var;
        this.a = launchActivity;
    }

    @Override
    public final void b(int i) {
        VoIPService sharedInstance;
        int i2;
        int v0;
        int i3;
        int i4;
        int i5;
        String str;
        ul5 ul5Var = this.b;
        c8 c8Var = ul5Var.h3;
        if (i == -1) {
            ul5Var.onBackPressed();
        } else if (i == 1) {
            ul5Var.S2.b.join_muted = false;
            ul5Var.y1();
        } else if (i == 2) {
            ul5Var.S2.b.join_muted = true;
            ul5Var.y1();
        } else if (i == 3) {
            ul5Var.W0(false);
        } else if (i == 12) {
            ul5Var.r1(true);
        } else if (i == 13) {
            ul5Var.r1(false);
        } else if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ul5Var.getContext());
            boolean W = fh2.W(ul5Var.R2);
            ef efVar = alertDialog$Builder.a;
            if (W) {
                efVar.V = uo6.M0(2131742927, null);
                efVar.X = uo6.M0(2131742928, null);
            } else {
                efVar.V = uo6.M0(2131742826, null);
                efVar.X = uo6.M0(2131742827, null);
            }
            efVar.M = d7c.Yg;
            alertDialog$Builder.j(uo6.M0(2131742828, null), new ok5(this));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            efVar.k(d7c.v0(null, d7c.dh, false));
            efVar.show();
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.eh, null);
            }
            efVar.p(d7c.v0(null, d7c.Qg, false));
        } else if (i == 9) {
            ul5Var.c3.callOnClick();
        } else if (i == 5) {
            dh2 dh2Var = ul5Var.S2;
            if (dh2Var.w) {
                boolean z = dh2Var.b.record_video_active;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ul5Var.getContext());
                int i6 = d7c.Yg;
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.M = i6;
                efVar2.V = uo6.M0(2131742766, null);
                if (fh2.W(ul5Var.R2)) {
                    efVar2.X = uo6.M0(2131742899, null);
                } else {
                    efVar2.X = uo6.M0(2131742767, null);
                }
                alertDialog$Builder2.j(uo6.M0(2131744294, null), new r71((byte) 7, this, z));
                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                efVar2.k(d7c.v0(null, d7c.dh, false));
                efVar2.show();
                efVar2.p(d7c.v0(null, d7c.Wg, false));
                return;
            }
            rk5 rk5Var = new rk5(this, ul5Var.getContext(), ul5Var.R2, ul5Var.x4);
            if (ul5Var.e1()) {
                rk5Var.A0(2);
            } else {
                rk5Var.show();
            }
        } else if (i == 7) {
            ul5Var.d2 = true;
            ul5Var.o3.setVisibility(0);
            ul5Var.p3.setVisibility(0);
            ul5Var.d3.setVisibility(8);
            ul5Var.r3.setVisibility(8);
            ul5Var.s3.setVisibility(8);
            ul5Var.q3.setVisibility(8);
            ul5Var.l3.setVisibility(8);
            ul5Var.e3.setVisibility(8);
            ul5Var.m3.setVisibility(8);
            ul5Var.n3.setVisibility(8);
            ul5Var.c2.setVisibility(8);
            ul5Var.f3.setVisibility(8);
            ul5Var.g3.setVisibility(8);
            c8Var.setVisibility(8);
            t7 t7Var = ul5Var.a3;
            o8 o8Var = t7Var.d;
            if (o8Var != null && o8Var.isShowing()) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
                Point point = cn.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(k09.g(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                t7Var.W(true, true);
            }
        } else if (i == 6) {
            ul5Var.p2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(ul5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(d7c.R(ul5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ul5Var.getContext());
            int i7 = d7c.Yg;
            ef efVar3 = alertDialog$Builder3.a;
            efVar3.M = i7;
            if (fh2.W(ul5Var.R2)) {
                efVar3.V = uo6.M0(2131742898, null);
            } else {
                efVar3.V = uo6.M0(2131742765, null);
            }
            efVar3.B0 = false;
            alertDialog$Builder3.g(uo6.M0(2131752532, null), new um4(editTextBoldCursor, (byte) 1));
            LinearLayout linearLayout = new LinearLayout(ul5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i8 = d7c.Wg;
            f8c.X(editTextBoldCursor, i8, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = ul5Var.R2;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            editTextBoldCursor.setHint(str);
            f8c.D(editTextBoldCursor, d7c.Xg, null);
            f8c.l(editTextBoldCursor, 30, i8, null);
            editTextBoldCursor.setCursorSize(cn.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, cn.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, eff.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new vm4(alertDialog$Builder3, (byte) 1));
            editTextBoldCursor.addTextChangedListener(new ym4(editTextBoldCursor, (byte) 1));
            if (!TextUtils.isEmpty(ul5Var.S2.b.title)) {
                editTextBoldCursor.setText(ul5Var.S2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(uo6.M0(2131745508, null), new cz2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            efVar3.k(d7c.v0(null, d7c.Og, false));
            efVar3.setOnShowListener(new pk5(this, efVar3, editTextBoldCursor, (byte) 0));
            efVar3.setOnDismissListener(new xm4(editTextBoldCursor, (byte) 1));
            efVar3.show();
            efVar3.p(d7c.v0(null, i8, false));
            editTextBoldCursor.requestFocus();
        } else if (i == 8) {
            a96.A0(ul5Var.getContext(), -ul5Var.V0(), ul5Var.m1, null, 2, ul5Var.t2, new ok5(this));
        } else if (i == 14) {
            cq7.g1().edit().putBoolean("asr_live_captions", !yl6.a()).apply();
            boolean a = yl6.a();
            ul5Var.i3.a(a, true);
            if (a) {
                i5 = 2131744763;
            } else {
                i5 = 2131744764;
            }
            c8Var.setSubtext(uo6.M0(i5, null));
            ul5Var.C1();
        } else if (i == 11) {
            xwa.E0 = !xwa.E0;
            SharedPreferences.Editor edit = cq7.g1().edit();
            edit.putBoolean("noiseSupression", xwa.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(xwa.E0);
            }
        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            y50.t(null, 2131742944, arrayList, 2131232445, arrayList2);
            arrayList3.add(0);
            if (sharedInstance.hasEarpiece()) {
                if (sharedInstance.isHeadsetPlugged()) {
                    i3 = 2131742946;
                } else {
                    i3 = 2131742945;
                }
                arrayList.add(uo6.M0(i3, null));
                if (sharedInstance.isHeadsetPlugged()) {
                    i4 = 2131232441;
                } else {
                    i4 = 2131232443;
                }
                arrayList2.add(Integer.valueOf(i4));
                arrayList3.add(1);
            }
            if (sharedInstance.isBluetoothHeadsetConnected()) {
                String str2 = sharedInstance.currentBluetoothDeviceName;
                if (str2 == null) {
                    str2 = uo6.M0(2131742948, null);
                }
                arrayList.add(str2);
                arrayList2.add(2131232440);
                arrayList3.add(2);
            }
            int size = arrayList.size();
            CharSequence[] charSequenceArr = new CharSequence[size];
            int[] iArr = new int[size];
            for (int i9 = 0; i9 < size; i9++) {
                charSequenceArr[i9] = (CharSequence) arrayList.get(i9);
                iArr[i9] = ((Integer) arrayList2.get(i9)).intValue();
            }
            h01 h01Var = new h01(1, (z6c) null, (Context) this.a, false);
            h01Var.E();
            h01Var.R = uo6.M0(2131742688, null);
            h01Var.S = true;
            jj jjVar = new jj((Object) this, arrayList3, (byte) 6);
            h01Var.O = charSequenceArr;
            h01Var.P = iArr;
            h01Var.N = jjVar;
            int i10 = d7c.Tg;
            h01Var.o0(d7c.v0(null, i10, false));
            h01Var.F(d7c.v0(null, i10, false));
            if (sharedInstance.getCurrentAudioRoute() == 1) {
                i2 = 0;
            } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            h01Var.show();
            int v02 = d7c.v0(null, d7c.Wg, false);
            zz0 zz0Var = h01Var.n0;
            if (zz0Var != null) {
                zz0Var.setTextColor(v02);
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList4 = h01Var.y0;
                if (i11 < arrayList4.size()) {
                    b01 b01Var = (b01) arrayList4.get(i11);
                    if (i11 == i2) {
                        v0 = d7c.v0(null, d7c.Yg, false);
                        b01Var.f = true;
                    } else {
                        v0 = d7c.v0(null, d7c.Wg, false);
                    }
                    b01Var.setTextColor(v0);
                    b01Var.setIconColor(v0);
                    int i12 = d7c.Qg;
                    k3a d0 = d7c.d0(mr2.p(d7c.v0(null, i12, false), 12), 2, -1);
                    b8c g = f8c.g(i12, 12);
                    b01Var.setBackground(d0);
                    f8c.j(b01Var, d0, null, g, null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }
}
