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
public final class xe5 extends d6 {
    public final LaunchActivity a;
    public final vf5 b;

    public xe5(vf5 vf5Var, LaunchActivity launchActivity) {
        this.b = vf5Var;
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
        vf5 vf5Var = this.b;
        c8 c8Var = vf5Var.e3;
        if (i == -1) {
            vf5Var.onBackPressed();
        } else if (i == 1) {
            vf5Var.P2.b.join_muted = false;
            vf5Var.x1();
        } else if (i == 2) {
            vf5Var.P2.b.join_muted = true;
            vf5Var.x1();
        } else if (i == 3) {
            vf5Var.V0(false);
        } else if (i == 12) {
            vf5Var.q1(true);
        } else if (i == 13) {
            vf5Var.q1(false);
        } else if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vf5Var.getContext());
            boolean W = bf2.W(vf5Var.O2);
            de deVar = alertDialog$Builder.a;
            if (W) {
                deVar.S = ii6.M0(2131743036, null);
                deVar.U = ii6.M0(2131743037, null);
            } else {
                deVar.S = ii6.M0(2131742935, null);
                deVar.U = ii6.M0(2131742936, null);
            }
            deVar.J = eyb.Yg;
            alertDialog$Builder.j(ii6.M0(2131742937, null), new qe5(this));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            deVar.k(eyb.v0(null, eyb.dh, false));
            deVar.show();
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                gzb.X(textView, eyb.eh, null);
            }
            deVar.p(eyb.v0(null, eyb.Qg, false));
        } else if (i == 9) {
            vf5Var.Z2.callOnClick();
        } else if (i == 5) {
            ze2 ze2Var = vf5Var.P2;
            if (ze2Var.w) {
                boolean z = ze2Var.b.record_video_active;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vf5Var.getContext());
                int i6 = eyb.Yg;
                de deVar2 = alertDialog$Builder2.a;
                deVar2.J = i6;
                deVar2.S = ii6.M0(2131742875, null);
                if (bf2.W(vf5Var.O2)) {
                    deVar2.U = ii6.M0(2131743008, null);
                } else {
                    deVar2.U = ii6.M0(2131742876, null);
                }
                alertDialog$Builder2.j(ii6.M0(2131744401, null), new c61((byte) 7, this, z));
                alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                deVar2.k(eyb.v0(null, eyb.dh, false));
                deVar2.show();
                deVar2.p(eyb.v0(null, eyb.Wg, false));
                return;
            }
            se5 se5Var = new se5(this, vf5Var.getContext(), vf5Var.O2, vf5Var.u4);
            if (vf5Var.d1()) {
                se5Var.z0(2);
            } else {
                se5Var.show();
            }
        } else if (i == 7) {
            vf5Var.a2 = true;
            vf5Var.l3.setVisibility(0);
            vf5Var.m3.setVisibility(0);
            vf5Var.a3.setVisibility(8);
            vf5Var.o3.setVisibility(8);
            vf5Var.p3.setVisibility(8);
            vf5Var.n3.setVisibility(8);
            vf5Var.i3.setVisibility(8);
            vf5Var.b3.setVisibility(8);
            vf5Var.j3.setVisibility(8);
            vf5Var.k3.setVisibility(8);
            vf5Var.Z1.setVisibility(8);
            vf5Var.c3.setVisibility(8);
            vf5Var.d3.setVisibility(8);
            c8Var.setVisibility(8);
            t7 t7Var = vf5Var.X2;
            o8 o8Var = t7Var.d;
            if (o8Var != null && o8Var.isShowing()) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
                Point point = bm.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(dt8.f(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                t7Var.W(true, true);
            }
        } else if (i == 6) {
            vf5Var.m2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(vf5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(eyb.Q(vf5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(vf5Var.getContext());
            int i7 = eyb.Yg;
            de deVar3 = alertDialog$Builder3.a;
            deVar3.J = i7;
            if (bf2.W(vf5Var.O2)) {
                deVar3.S = ii6.M0(2131743007, null);
            } else {
                deVar3.S = ii6.M0(2131742874, null);
            }
            deVar3.y0 = false;
            alertDialog$Builder3.g(ii6.M0(2131752564, null), new di4(editTextBoldCursor, (byte) 1));
            LinearLayout linearLayout = new LinearLayout(vf5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i8 = eyb.Wg;
            gzb.X(editTextBoldCursor, i8, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = vf5Var.O2;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            editTextBoldCursor.setHint(str);
            gzb.D(editTextBoldCursor, eyb.Xg, null);
            gzb.l(editTextBoldCursor, 30, i8, null);
            editTextBoldCursor.setCursorSize(bm.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, j3f.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new ei4(alertDialog$Builder3, (byte) 1));
            editTextBoldCursor.addTextChangedListener(new hi4(editTextBoldCursor, (byte) 1));
            if (!TextUtils.isEmpty(vf5Var.P2.b.title)) {
                editTextBoldCursor.setText(vf5Var.P2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(ii6.M0(2131745586, null), new ww2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            deVar3.k(eyb.v0(null, eyb.Og, false));
            deVar3.setOnShowListener(new re5(this, deVar3, editTextBoldCursor, (byte) 0));
            deVar3.setOnDismissListener(new gi4(editTextBoldCursor, (byte) 1));
            deVar3.show();
            deVar3.p(eyb.v0(null, i8, false));
            editTextBoldCursor.requestFocus();
        } else if (i == 8) {
            o26.z0(vf5Var.getContext(), -vf5Var.U0(), vf5Var.j1, null, 2, vf5Var.q2, new qe5(this));
        } else if (i == 14) {
            mj7.e1().edit().putBoolean("asr_live_captions", !lf6.a()).apply();
            boolean a = lf6.a();
            vf5Var.f3.a(a, true);
            if (a) {
                i5 = 2131744870;
            } else {
                i5 = 2131744871;
            }
            c8Var.setSubtext(ii6.M0(i5, null));
            vf5Var.B1();
        } else if (i == 11) {
            hoa.E0 = !hoa.E0;
            SharedPreferences.Editor edit = mj7.e1().edit();
            edit.putBoolean("noiseSupression", hoa.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(hoa.E0);
            }
        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            o40.t(null, 2131743053, arrayList, 2131232440, arrayList2);
            arrayList3.add(0);
            if (sharedInstance.hasEarpiece()) {
                if (sharedInstance.isHeadsetPlugged()) {
                    i3 = 2131743055;
                } else {
                    i3 = 2131743054;
                }
                arrayList.add(ii6.M0(i3, null));
                if (sharedInstance.isHeadsetPlugged()) {
                    i4 = 2131232436;
                } else {
                    i4 = 2131232438;
                }
                arrayList2.add(Integer.valueOf(i4));
                arrayList3.add(1);
            }
            if (sharedInstance.isBluetoothHeadsetConnected()) {
                String str2 = sharedInstance.currentBluetoothDeviceName;
                if (str2 == null) {
                    str2 = ii6.M0(2131743057, null);
                }
                arrayList.add(str2);
                arrayList2.add(2131232435);
                arrayList3.add(2);
            }
            int size = arrayList.size();
            CharSequence[] charSequenceArr = new CharSequence[size];
            int[] iArr = new int[size];
            for (int i9 = 0; i9 < size; i9++) {
                charSequenceArr[i9] = (CharSequence) arrayList.get(i9);
                iArr[i9] = ((Integer) arrayList2.get(i9)).intValue();
            }
            vy0 vy0Var = new vy0(1, (ayb) null, (Context) this.a, false);
            vy0Var.G();
            vy0Var.O = ii6.M0(2131742797, null);
            vy0Var.P = true;
            ii iiVar = new ii((Object) this, arrayList3, (byte) 6);
            vy0Var.L = charSequenceArr;
            vy0Var.M = iArr;
            vy0Var.K = iiVar;
            int i10 = eyb.Tg;
            vy0Var.o0(eyb.v0(null, i10, false));
            vy0Var.H(eyb.v0(null, i10, false));
            if (sharedInstance.getCurrentAudioRoute() == 1) {
                i2 = 0;
            } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            vy0Var.show();
            int v02 = eyb.v0(null, eyb.Wg, false);
            ny0 ny0Var = vy0Var.k0;
            if (ny0Var != null) {
                ny0Var.setTextColor(v02);
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList4 = vy0Var.v0;
                if (i11 < arrayList4.size()) {
                    py0 py0Var = (py0) arrayList4.get(i11);
                    if (i11 == i2) {
                        v0 = eyb.v0(null, eyb.Yg, false);
                        py0Var.f = true;
                    } else {
                        v0 = eyb.v0(null, eyb.Wg, false);
                    }
                    py0Var.setTextColor(v0);
                    py0Var.setIconColor(v0);
                    int i12 = eyb.Qg;
                    xv9 c0 = eyb.c0(hp2.o(eyb.v0(null, i12, false), 12), 2, -1);
                    czb g = gzb.g(i12, 12);
                    py0Var.setBackground(c0);
                    gzb.j(py0Var, c0, null, g, null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }
}
