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
public final class zd5 extends d6 {
    public final LaunchActivity a;
    public final xe5 b;

    public zd5(xe5 xe5Var, LaunchActivity launchActivity) {
        this.b = xe5Var;
        this.a = launchActivity;
    }

    @Override
    public final void b(int i) {
        VoIPService sharedInstance;
        int i2;
        int x0;
        int i3;
        int i4;
        int i5;
        String str;
        xe5 xe5Var = this.b;
        c8 c8Var = xe5Var.e3;
        if (i == -1) {
            xe5Var.onBackPressed();
        } else if (i == 1) {
            xe5Var.P2.b.join_muted = false;
            xe5Var.x1();
        } else if (i == 2) {
            xe5Var.P2.b.join_muted = true;
            xe5Var.x1();
        } else if (i == 3) {
            xe5Var.V0(false);
        } else if (i == 12) {
            xe5Var.q1(true);
        } else if (i == 13) {
            xe5Var.q1(false);
        } else if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xe5Var.getContext());
            boolean W = ve2.W(xe5Var.O2);
            ce ceVar = alertDialog$Builder.a;
            if (W) {
                ceVar.S = jh6.M0(2131743053, null);
                ceVar.U = jh6.M0(2131743054, null);
            } else {
                ceVar.S = jh6.M0(2131742952, null);
                ceVar.U = jh6.M0(2131742953, null);
            }
            ceVar.J = jwb.eh;
            alertDialog$Builder.j(jh6.M0(2131742954, null), new sd5(this));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            ceVar.k(jwb.x0(null, jwb.jh, false));
            ceVar.show();
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.kh, null);
            }
            ceVar.p(jwb.x0(null, jwb.Wg, false));
        } else if (i == 9) {
            xe5Var.Z2.callOnClick();
        } else if (i == 5) {
            te2 te2Var = xe5Var.P2;
            if (te2Var.w) {
                boolean z = te2Var.b.record_video_active;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xe5Var.getContext());
                int i6 = jwb.eh;
                ce ceVar2 = alertDialog$Builder2.a;
                ceVar2.J = i6;
                ceVar2.S = jh6.M0(2131742892, null);
                if (ve2.W(xe5Var.O2)) {
                    ceVar2.U = jh6.M0(2131743025, null);
                } else {
                    ceVar2.U = jh6.M0(2131742893, null);
                }
                alertDialog$Builder2.j(jh6.M0(2131744417, null), new c61((byte) 7, this, z));
                alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                ceVar2.k(jwb.x0(null, jwb.jh, false));
                ceVar2.show();
                ceVar2.p(jwb.x0(null, jwb.ch, false));
                return;
            }
            ud5 ud5Var = new ud5(this, xe5Var.getContext(), xe5Var.O2, xe5Var.u4);
            if (xe5Var.d1()) {
                ud5Var.z0(2);
            } else {
                ud5Var.show();
            }
        } else if (i == 7) {
            xe5Var.a2 = true;
            xe5Var.l3.setVisibility(0);
            xe5Var.m3.setVisibility(0);
            xe5Var.a3.setVisibility(8);
            xe5Var.o3.setVisibility(8);
            xe5Var.p3.setVisibility(8);
            xe5Var.n3.setVisibility(8);
            xe5Var.i3.setVisibility(8);
            xe5Var.b3.setVisibility(8);
            xe5Var.j3.setVisibility(8);
            xe5Var.k3.setVisibility(8);
            xe5Var.Z1.setVisibility(8);
            xe5Var.c3.setVisibility(8);
            xe5Var.d3.setVisibility(8);
            c8Var.setVisibility(8);
            t7 t7Var = xe5Var.X2;
            o8 o8Var = t7Var.d;
            if (o8Var != null && o8Var.isShowing()) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
                Point point = am.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(zr8.f(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                t7Var.W(true, true);
            }
        } else if (i == 6) {
            xe5Var.m2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(xe5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(jwb.T(xe5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(xe5Var.getContext());
            int i7 = jwb.eh;
            ce ceVar3 = alertDialog$Builder3.a;
            ceVar3.J = i7;
            if (ve2.W(xe5Var.O2)) {
                ceVar3.S = jh6.M0(2131743024, null);
            } else {
                ceVar3.S = jh6.M0(2131742891, null);
            }
            ceVar3.y0 = false;
            alertDialog$Builder3.g(jh6.M0(2131752564, null), new nh4(editTextBoldCursor, (byte) 1));
            LinearLayout linearLayout = new LinearLayout(xe5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i8 = jwb.ch;
            hxb.X(editTextBoldCursor, i8, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = xe5Var.O2;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            editTextBoldCursor.setHint(str);
            hxb.D(editTextBoldCursor, jwb.dh, null);
            hxb.l(editTextBoldCursor, 30, i8, null);
            editTextBoldCursor.setCursorSize(am.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, am.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, b1f.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new oh4(alertDialog$Builder3, (byte) 1));
            editTextBoldCursor.addTextChangedListener(new rh4(editTextBoldCursor, (byte) 1));
            if (!TextUtils.isEmpty(xe5Var.P2.b.title)) {
                editTextBoldCursor.setText(xe5Var.P2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(jh6.M0(2131745602, null), new jw2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            ceVar3.k(jwb.x0(null, jwb.Ug, false));
            ceVar3.setOnShowListener(new td5(this, ceVar3, editTextBoldCursor, (byte) 0));
            ceVar3.setOnDismissListener(new qh4(editTextBoldCursor, (byte) 1));
            ceVar3.show();
            ceVar3.p(jwb.x0(null, i8, false));
            editTextBoldCursor.requestFocus();
        } else if (i == 8) {
            p16.z0(xe5Var.getContext(), -xe5Var.U0(), xe5Var.j1, null, 2, xe5Var.q2, new sd5(this));
        } else if (i == 14) {
            li7.e1().edit().putBoolean("asr_live_captions", !me6.a()).apply();
            boolean a = me6.a();
            xe5Var.f3.a(a, true);
            if (a) {
                i5 = 2131744886;
            } else {
                i5 = 2131744887;
            }
            c8Var.setSubtext(jh6.M0(i5, null));
            xe5Var.B1();
        } else if (i == 11) {
            uma.D0 = !uma.D0;
            SharedPreferences.Editor edit = li7.e1().edit();
            edit.putBoolean("noiseSupression", uma.D0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(uma.D0);
            }
        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            j10.s(null, 2131743070, arrayList, 2131232440, arrayList2);
            arrayList3.add(0);
            if (sharedInstance.hasEarpiece()) {
                if (sharedInstance.isHeadsetPlugged()) {
                    i3 = 2131743072;
                } else {
                    i3 = 2131743071;
                }
                arrayList.add(jh6.M0(i3, null));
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
                    str2 = jh6.M0(2131743074, null);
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
            vy0 vy0Var = new vy0(1, (ewb) null, (Context) this.a, false);
            vy0Var.F();
            vy0Var.O = jh6.M0(2131742814, null);
            vy0Var.P = true;
            hi hiVar = new hi((Object) this, arrayList3, (byte) 6);
            vy0Var.L = charSequenceArr;
            vy0Var.M = iArr;
            vy0Var.K = hiVar;
            int i10 = jwb.Zg;
            vy0Var.o0(jwb.x0(null, i10, false));
            vy0Var.G(jwb.x0(null, i10, false));
            if (sharedInstance.getCurrentAudioRoute() == 1) {
                i2 = 0;
            } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            vy0Var.show();
            int x02 = jwb.x0(null, jwb.ch, false);
            ny0 ny0Var = vy0Var.k0;
            if (ny0Var != null) {
                ny0Var.setTextColor(x02);
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList4 = vy0Var.v0;
                if (i11 < arrayList4.size()) {
                    py0 py0Var = (py0) arrayList4.get(i11);
                    if (i11 == i2) {
                        x0 = jwb.x0(null, jwb.eh, false);
                        py0Var.f = true;
                    } else {
                        x0 = jwb.x0(null, jwb.ch, false);
                    }
                    py0Var.setTextColor(x0);
                    py0Var.setIconColor(x0);
                    int i12 = jwb.Wg;
                    pg0 f0 = jwb.f0(vo2.o(jwb.x0(null, i12, false), 12), 2, -1);
                    dxb g = hxb.g(i12, 12);
                    py0Var.setBackground(f0);
                    hxb.j(py0Var, f0, null, g, null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }
}
