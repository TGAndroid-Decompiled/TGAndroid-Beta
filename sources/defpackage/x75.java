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
public final class x75 implements View.OnClickListener {
    public final byte a;
    public final lb5 b;

    public x75(lb5 lb5Var, byte b) {
        this.a = b;
        this.b = lb5Var;
    }

    @Override
    public final void onClick(View view) {
        String M0;
        byte b = this.a;
        int i = 2;
        lb5 lb5Var = this.b;
        switch (b) {
            case 0:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (sharedInstance.getVideoState(true) == 2) {
                        sharedInstance.stopScreenCapture();
                        return;
                    }
                    LaunchActivity launchActivity = lb5Var.b2;
                    if (launchActivity != null) {
                        lb5Var.b2.startActivityForResult(((MediaProjectionManager) launchActivity.getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                lb5Var.b3.p();
                lb5Var.b2.t0(new qsa());
                lb5Var.dismiss();
                return;
            case 2:
                ed2 ed2Var = lb5Var.T2;
                if (ed2Var != null && ed2Var.w) {
                    lb5Var.C1(lb5Var.H1.getTitleTextView());
                    return;
                }
                return;
            case 3:
                r95 r95Var = lb5Var.A1;
                if (r95Var.m()) {
                    r95Var.j();
                    return;
                } else {
                    r95Var.d();
                    return;
                }
            case 4:
                Editable text = lb5Var.A1.getText();
                TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                tL_textWithEntities.text = text.toString();
                tL_textWithEntities.entities = qu6.d0(lb5Var.a).Y(new CharSequence[]{text}, true, true);
                lb5Var.u1(tL_textWithEntities);
                return;
            case 5:
                int G0 = lb5Var.G0();
                if (G0 > 0 && G0 != Integer.MAX_VALUE) {
                    lb5Var.J1.z0(0, G0, null);
                }
                qu3 qu3Var = lb5Var.A1.a;
                qu3Var.requestFocus();
                hl.F3(qu3Var);
                return;
            case 6:
                ed2 ed2Var2 = lb5Var.T2;
                if (ed2Var2 != null && !ed2Var2.k()) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(lb5Var.getContext(), false);
                        return;
                    }
                    return;
                }
                lb5Var.b1(false);
                return;
            case 7:
                ed2 ed2Var3 = lb5Var.T2;
                if (ed2Var3 != null && ed2Var3.w) {
                    lb5Var.C1(lb5Var.H1.getTitleTextView());
                    return;
                }
                return;
            case 8:
                ed2 ed2Var4 = lb5Var.T2;
                if (ed2Var4 != null && ed2Var4.w) {
                    lb5Var.C1(lb5Var.H1.getTitleTextView());
                    return;
                }
                return;
            case 9:
                ArrayList arrayList = lb5Var.R3;
                p59 p59Var = lb5Var.w4;
                h95 h95Var = lb5Var.T3;
                l04 l04Var = h95Var.i0;
                if (h95Var.h0) {
                    hl.r(l04Var);
                }
                hl.e3(l04Var, 3000L);
                h95Var.h0 = true;
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                    sharedInstance2.switchCamera();
                    if (lb5Var.x4 == 18) {
                        lb5Var.x4 = (byte) 39;
                        p59Var.K(39);
                        p59Var.start();
                    } else {
                        p59Var.I(0, false, false);
                        lb5Var.x4 = (byte) 18;
                        p59Var.K(18);
                        p59Var.start();
                    }
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        mc5 mc5Var = (mc5) arrayList.get(i2);
                        fd2 fd2Var = mc5Var.x;
                        if (fd2Var.a.self && !fd2Var.b) {
                            ic5 ic5Var = mc5Var.a;
                            if (mc5Var.H0 == null) {
                                mc5Var.I0 = false;
                                ImageView imageView = mc5Var.x0;
                                if (imageView == null) {
                                    mc5Var.x0 = new ImageView(mc5Var.getContext());
                                } else {
                                    imageView.animate().cancel();
                                }
                                if (ic5Var.d.c.P) {
                                    Bitmap bitmap = ic5Var.e.getBitmap(100, 100);
                                    if (bitmap != null) {
                                        Utilities.blurBitmap(bitmap, 3);
                                        mc5Var.x0.setBackground(new BitmapDrawable(bitmap));
                                    }
                                    mc5Var.x0.setAlpha(0.0f);
                                } else {
                                    mc5Var.x0.setAlpha(1.0f);
                                }
                                if (mc5Var.x0.getParent() == null) {
                                    ic5Var.addView(mc5Var.x0);
                                }
                                ((FrameLayout.LayoutParams) mc5Var.x0.getLayoutParams()).gravity = 17;
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                mc5Var.H0 = ofFloat;
                                ofFloat.addUpdateListener(new hc5(mc5Var, (byte) 1));
                                mc5Var.H0.addListener(new kc5(mc5Var, (byte) 2));
                                mc5Var.H0.setDuration(400L);
                                mc5Var.H0.setInterpolator(v43.f);
                                mc5Var.H0.start();
                            }
                        }
                    }
                    return;
                }
                return;
            case 10:
                if (lb5Var.Z0() != 1) {
                    i = 1;
                } else {
                    VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                    if (sharedInstance3 == null || !sharedInstance3.isBluetoothHeadsetConnected()) {
                        i = 0;
                    }
                }
                lb5Var.n5 = Integer.valueOf(i);
                lb5Var.M1(true, true);
                lb5Var.n5 = null;
                hl.d3(new jw1(lb5Var, i, (byte) 1));
                return;
            case 11:
                r7 r7Var = lb5Var.b3;
                a8 a8Var = lb5Var.p3;
                a8 a8Var2 = lb5Var.q3;
                a8 a8Var3 = lb5Var.g3;
                ed2 ed2Var5 = lb5Var.T2;
                if (ed2Var5 != null && !lb5Var.T3.b) {
                    if (ed2Var5.b.join_muted) {
                        int i3 = xrb.Yg;
                        a8Var.d(xrb.w0(null, i3, false), xrb.w0(null, i3, false));
                        a8Var.setChecked(false);
                        int i4 = xrb.nh;
                        a8Var2.d(xrb.w0(null, i4, false), xrb.w0(null, i4, false));
                        a8Var2.setChecked(true);
                    } else {
                        int i5 = xrb.nh;
                        a8Var.d(xrb.w0(null, i5, false), xrb.w0(null, i5, false));
                        a8Var.setChecked(true);
                        int i6 = xrb.Yg;
                        a8Var2.d(xrb.w0(null, i6, false), xrb.w0(null, i6, false));
                        a8Var2.setChecked(false);
                    }
                    lb5Var.e2 = false;
                    r7Var.u(1);
                    r7Var.u(2);
                    if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().hasEarpiece() || VoIPService.getSharedInstance().isBluetoothHeadsetConnected())) {
                        int currentAudioRoute = VoIPService.getSharedInstance().getCurrentAudioRoute();
                        if (currentAudioRoute == 2) {
                            a8Var3.setIcon(2131232433);
                            if (VoIPService.getSharedInstance().currentBluetoothDeviceName != null) {
                                M0 = VoIPService.getSharedInstance().currentBluetoothDeviceName;
                            } else {
                                M0 = xd6.M0(2131743147, null);
                            }
                            a8Var3.setSubtext(M0);
                        } else {
                            int i7 = 2131743144;
                            int i8 = 2131232436;
                            if (currentAudioRoute == 0) {
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i8 = 2131232434;
                                }
                                a8Var3.setIcon(i8);
                                if (VoIPService.getSharedInstance().isHeadsetPlugged()) {
                                    i7 = 2131743145;
                                }
                                a8Var3.setSubtext(xd6.M0(i7, null));
                            } else if (currentAudioRoute == 1) {
                                if (VoipAudioManager.get().isSpeakerphoneOn()) {
                                    a8Var3.setIcon(2131232438);
                                    a8Var3.setSubtext(xd6.M0(2131743143, null));
                                } else {
                                    a8Var3.setIcon(2131232436);
                                    a8Var3.setSubtext(xd6.M0(2131743144, null));
                                }
                            }
                        }
                    }
                    lb5Var.F1();
                    r7Var.U(null, null);
                    return;
                }
                return;
            default:
                tc5.g0 = false;
                lb5Var.dismiss();
                return;
        }
    }
}
