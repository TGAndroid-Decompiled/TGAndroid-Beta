package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.SurfaceView;
import android.widget.ImageView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_setAccountTTL;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class yb7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yb7(s58 s58Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = s58Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb7.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        kyc kycVar = (kyc) this.e;
        jn8 jn8Var = ((en8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            pq7.v1(jn8Var.g2).o4(tL_stories_stories.users, false);
            pq7.v1(jn8Var.g2).h4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    kycVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        kycVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        a27 a27Var = (a27) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        if (a27Var.g != null) {
            try {
                new File(a27Var.g).delete();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        a27Var.d = -1L;
        a27Var.g = str;
        a27Var.e = null;
        a27Var.f = null;
        photoViewer.s5.b.setLoading(false);
        cu8 cu8Var = photoViewer.d;
        if (cu8Var != null) {
            cu8Var.X(photoViewer.R4);
        }
        ks8 ks8Var = photoViewer.k1;
        if (ks8Var != null) {
            ks8Var.setImage(bitmap);
        }
        photoViewer.p2(0);
        CheckBox checkBox = photoViewer.R0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        a27 a27Var = (a27) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((a27) this.c).I);
        if (decodeFile == null) {
            cn.g3(new vq8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(a27Var.I, iArr, 0L);
        int max = Math.max(iArr[1], a27Var.F);
        int max2 = Math.max(iArr[2], a27Var.G);
        if ((iArr[8] / 90) % 2 == 1) {
            max2 = max;
            max = max2;
        }
        float f = max;
        float f2 = max2;
        float max3 = Math.max(decodeFile.getWidth() / f, decodeFile.getHeight() / f2);
        int i = (int) (f2 * max3);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f * max3), i, config);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        canvas.translate(createBitmap.getWidth() / 2, createBitmap.getHeight() / 2);
        float max4 = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
        canvas.scale(max4, max4);
        canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2, (-decodeFile.getHeight()) / 2, paint);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            fileOutputStream.close();
            Bitmap createBitmap2 = Bitmap.createBitmap(cn.M(26.0f), cn.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            cn.g3(new yb7(photoViewer, a27Var, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            tk4.g(e, true);
            cn.g3(new vq8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        pr8 pr8Var = (pr8) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        ImageView imageView = photoViewer.A3;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
            photoViewer.A3.setVisibility(0);
            SurfaceView surfaceView = photoViewer.G2;
            if (surfaceView != null) {
                surfaceView.setVisibility(4);
            }
            if (!zArr[0]) {
                zArr[0] = true;
                pr8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        hwc hwcVar = (hwc) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((ds8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.X;
            ArrayList arrayList = photoViewer.h7;
            pq7.v1(i).o4(tL_photos_photo.users, false);
            TLRPC.User a2 = pq7.v1(photoViewer.X).a2(Long.valueOf(hwcVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (a2 != null) {
                    a2.photo.photo_id = tL_photos_photo.photo.id;
                    hwcVar.v(a2);
                    hwcVar.u(true);
                }
            }
        }
    }

    private final void h() {
        s39 s39Var = (s39) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        bsb bsbVar = (bsb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        to0 to0Var = s39Var.K;
        Bitmap bitmap = s39Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            s39Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        s39Var.a = bitmap2;
        if (bsbVar != null && !bsbVar.c && bsbVar.K && bitmap2 != null) {
            bsbVar.k0 = bitmap2.getWidth();
            bsbVar.l0 = s39Var.a.getHeight();
            bsbVar.z();
        }
        if (zArr[0] && bsbVar != null && to0Var != null && s39Var.a != null) {
            to0Var.e();
            to0Var.f(bsbVar.b(0.2f, s39Var.a), false);
            bub bubVar = s39Var.w;
            if (bubVar != null) {
                bubVar.run();
            }
        }
        s39Var.r();
        s39Var.invalidate();
    }

    private final void i() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        ef efVar = (ef) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLMethod_account_setAccountTTL tLMethod_account_setAccountTTL = (TLMethod_account_setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            efVar.dismiss();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.U = true;
            privacySettingsActivity.getContactsController().L = tLMethod_account_setAccountTTL.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    private final void j() {
        RectF rectF = ProfileActivity.o7;
        ((ProfileActivity) this.b).X2((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb7.run():void");
    }

    public yb7(pq7 pq7Var, ArrayList arrayList, TLRPC.updates_Difference updates_difference, mv6 mv6Var) {
        this.a = (byte) 6;
        this.b = pq7Var;
        this.d = arrayList;
        this.c = updates_difference;
        this.e = mv6Var;
    }

    public yb7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
