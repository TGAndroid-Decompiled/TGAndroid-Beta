package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class zl3 implements ku5 {
    public final om3 a;

    public zl3(om3 om3Var) {
        this.a = om3Var;
    }

    @Override
    public final void J(float f) {
        e41 e41Var = this.a.k4;
        if (e41Var != null) {
            ((v31) e41Var.e).setProgress(f * 0.9f);
        }
    }

    @Override
    public final void P(boolean z, boolean z2) {
        cyb cybVar;
        cyb cybVar2;
        int i;
        om3 om3Var = this.a;
        e41 e41Var = om3Var.k4;
        if (e41Var != null) {
            e41Var.b();
            om3Var.k4 = null;
        }
        Activity parentActivity = om3Var.getParentActivity();
        cybVar = ((e) om3Var).resourceProvider;
        ?? z21Var = new z21(parentActivity, cybVar);
        u31 u31Var = new u31(z21Var, parentActivity);
        z21Var.b = u31Var;
        u31Var.setWillNotDraw(false);
        z21Var.addView(u31Var, l3f.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        mf0 mf0Var = new mf0(parentActivity);
        z21Var.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(14.0f));
        u31Var.addView(mf0Var, l3f.e(28, 28, 17));
        jo joVar = new jo(parentActivity, false, false, false);
        z21Var.d = joVar;
        joVar.setTypeface(Typeface.SANS_SERIF);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        z21Var.addView(joVar, l3f.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        z21Var.setTextColor(z21Var.getThemedColor(gyb.qj));
        z21Var.setBackground(z21Var.getThemedColor(gyb.oj));
        if (z) {
            mf0Var.setImageBitmap(om3Var.h4.r);
        } else {
            mf0Var.setImageBitmap(PhotoViewer.r0().B4.n());
        }
        Activity parentActivity2 = om3Var.getParentActivity();
        cybVar2 = ((e) om3Var).resourceProvider;
        c41 c41Var = new c41(cybVar2, parentActivity2, true);
        c41Var.e(ki6.M0(2131743118, null));
        c41Var.b = new xf3(this, (byte) 8);
        z21Var.setButton(c41Var);
        z21Var.getButton().setVisibility(8);
        if (z2) {
            i = 2131742249;
        } else {
            i = 2131742251;
        }
        joVar.c(ki6.M0(i, null), true, true);
        e41 b = m41.b0(om3Var).b(z21Var, -1);
        om3Var.k4 = b;
        b.s = false;
        b.i(false);
        e41 e41Var2 = om3Var.k4;
        e41Var2.t = true;
        e41Var2.j();
    }

    @Override
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        bm.f3(new Runnable() {
            @Override
            public final void run() {
                a aVar;
                zl3 zl3Var = zl3.this;
                om3 om3Var = zl3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    om3Var.i4 = photoSize2.location;
                    om3Var.j4 = photoSize.location;
                } else if (om3Var.i4 == null) {
                    return;
                } else {
                    TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tL_photos_uploadProfilePhoto.file = inputFile3;
                        tL_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tL_photos_uploadProfilePhoto.video = inputFile4;
                        int i = tL_photos_uploadProfilePhoto.flags;
                        tL_photos_uploadProfilePhoto.video_start_ts = d;
                        tL_photos_uploadProfilePhoto.flags = i | 6;
                    }
                    if (videoSize2 != null) {
                        tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tL_photos_uploadProfilePhoto.flags |= 16;
                    }
                    om3Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new ik1(zl3Var, str, z, (byte) 2));
                }
                aVar = ((e) om3Var).actionBar;
                aVar.x().requestLayout();
            }
        });
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final bm8 getCloseIntoObject() {
        om3 om3Var = this.a;
        e41 e41Var = om3Var.k4;
        if (e41Var != null) {
            v31 v31Var = (v31) e41Var.e;
            bm8 bm8Var = new bm8();
            int[] iArr = new int[2];
            mf0 mf0Var = v31Var.c;
            mf0 mf0Var2 = v31Var.c;
            mf0Var.getLocationInWindow(iArr);
            bm8Var.b = iArr[0];
            bm8Var.c = iArr[1];
            bm8Var.d = om3Var.fragmentView;
            ImageReceiver imageReceiver = mf0Var2.getImageReceiver();
            bm8Var.a = imageReceiver;
            bm8Var.e = imageReceiver.p();
            bm8Var.i = 0;
            bm8Var.h = bm8Var.a.X0;
            bm8Var.k = mf0Var2.getScaleX();
            return bm8Var;
        }
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final void U() {
    }
}
