package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.projection.MediaProjectionManager;
import android.text.Editable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class y95 implements View.OnClickListener {
    public final byte a;
    public final nd5 b;

    public y95(nd5 nd5Var, byte b) {
        this.a = b;
        this.b = nd5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        nd5 nd5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = nd5Var.X1;
                    if (launchActivity != null) {
                        nd5Var.X1.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                nd5Var.X2.p();
                nd5Var.X1.t0(new bwa());
                nd5Var.dismiss();
                return;
            case 2:
                le2 le2Var = nd5Var.P2;
                if (le2Var != null && le2Var.w) {
                    nd5Var.w1(nd5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                sb5 sb5Var = nd5Var.w1;
                if (sb5Var.o()) {
                    sb5Var.k();
                    return;
                } else {
                    sb5Var.l();
                    return;
                }
            case 4:
                Editable text = nd5Var.w1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = sw6.d0(nd5Var.a).Y(new CharSequence[]{text}, true, true);
                nd5Var.o1(tL_textWithEntities);
                return;
            case 5:
                int A0 = nd5Var.A0();
                if (A0 > 0 && A0 != Integer.MAX_VALUE) {
                    nd5Var.F1.A0(0, A0, null);
                }
                sb5 sb5Var2 = nd5Var.w1;
                iw3 iw3Var = sb5Var2.a;
                iw3Var.requestFocus();
                ow3 ow3Var = sb5Var2.Q;
                if (ow3Var != null) {
                    ((w22) ((ghd) ow3Var).a).v(iw3Var);
                    return;
                } else {
                    pl.G3(iw3Var);
                    return;
                }
            case 6:
                le2 le2Var2 = nd5Var.P2;
                if (le2Var2 != null && !le2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(nd5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                nd5Var.V0(false);
                return;
            case 7:
                le2 le2Var3 = nd5Var.P2;
                if (le2Var3 != null && le2Var3.w) {
                    nd5Var.w1(nd5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                le2 le2Var4 = nd5Var.P2;
                if (le2Var4 != null && le2Var4.w) {
                    nd5Var.w1(nd5Var.D1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = nd5Var.N3;
                u89 u89Var = nd5Var.s4;
                ib5 ib5Var = nd5Var.P3;
                hw3 hw3Var = ib5Var.i0;
                if (ib5Var.h0) {
                    pl.r(hw3Var);
                }
                pl.f3(hw3Var, 3000L);
                ib5Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (nd5Var.t4 == 18) {
                        nd5Var.t4 = (byte) 39;
                        u89Var.L(39);
                        u89Var.start();
                    } else {
                        u89Var.J(0, false, false);
                        nd5Var.t4 = (byte) 18;
                        u89Var.L(18);
                        u89Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ne5 ne5Var = (ne5) arrayList.get(i2);
                        me2 me2Var = ne5Var.x;
                        if (me2Var.a.self && !me2Var.b) {
                            je5 je5Var = ne5Var.a;
                            if (ne5Var.H0 == null) {
                                ne5Var.I0 = false;
                                ImageView imageView = ne5Var.x0;
                                if (imageView == null) {
                                    ne5Var.x0 = new ImageView(ne5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (je5Var.d.c.P) {
                                    Bitmap bitmap = je5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        ne5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    ne5Var.x0.setAlpha(0.0f);
                                } else {
                                    ne5Var.x0.setAlpha(1.0f);
                                }
                                if (ne5Var.x0.getParent() == null) {
                                    je5Var.addView(ne5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) ne5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ne5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new ie5(ne5Var, (byte) 1));
                                ne5Var.H0.addListener(new le5(ne5Var, (byte) 2));
                                ne5Var.H0.setDuration(400L);
                                ne5Var.H0.setInterpolator(j63.f);
                                ne5Var.H0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (nd5Var.T0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                nd5Var.j5 = Integer.valueOf(i);
                nd5Var.G1(true, true);
                nd5Var.j5 = null;
                pl.e3(new ix1(nd5Var, i, (byte) 1));
                return;
            case 11:
                s7 s7Var = nd5Var.X2;
                b8 b8Var = nd5Var.l3;
                b8 b8Var2 = nd5Var.m3;
                b8 b8Var3 = nd5Var.c3;
                le2 le2Var5 = nd5Var.P2;
                if (le2Var5 != null && !nd5Var.P3.b) {
                    if (le2Var5.b.join_muted) {
                        int i3 = lvb.Yg;
                        b8Var.d(lvb.w0(null, i3, false), lvb.w0(null, i3, false));
                        b8Var.setChecked(false);
                        int i4 = lvb.nh;
                        b8Var2.d(lvb.w0(null, i4, false), lvb.w0(null, i4, false));
                        b8Var2.setChecked(true);
                    } else {
                        int i5 = lvb.nh;
                        b8Var.d(lvb.w0(null, i5, false), lvb.w0(null, i5, false));
                        b8Var.setChecked(true);
                        int i6 = lvb.Yg;
                        b8Var2.d(lvb.w0(null, i6, false), lvb.w0(null, i6, false));
                        b8Var2.setChecked(false);
                    }
                    nd5Var.a2 = false;
                    s7Var.u(1);
                    s7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            b8Var3.setIcon(2131232433);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = ag6.M0(2131743096, null);
                            }
                            b8Var3.setSubtext(M0);
                        } else {
                            int i7 = 2131743093;
                            int i8 = 2131232436;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i8 = 2131232434;
                                }
                                b8Var3.setIcon(i8);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131743094;
                                }
                                b8Var3.setSubtext(ag6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    b8Var3.setIcon(2131232438);
                                    b8Var3.setSubtext(ag6.M0(2131743092, null));
                                } else {
                                    b8Var3.setIcon(2131232436);
                                    b8Var3.setSubtext(ag6.M0(2131743093, null));
                                }
                            }
                        }
                    }
                    nd5Var.z1();
                    s7Var.U(null, null);
                    return;
                }
                return;
            default:
                ue5.g0 = false;
                nd5Var.dismiss();
                return;
        }
    }
}
