package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.SurfaceView;
import android.widget.ImageView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
public final class y37 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public y37(x57 x57Var, e47 e47Var, b37 b37Var, qq5 qq5Var) {
        this.a = (byte) 3;
        this.c = x57Var;
        this.b = e47Var;
        this.d = b37Var;
        this.e = qq5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y37.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y37.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        zmc zmcVar = (zmc) this.e;
        ff8 ff8Var = ((af8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            mj7.s1(ff8Var.d2).k4(tL_stories_stories.users, false);
            mj7.s1(ff8Var.d2).d4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    zmcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        zmcVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        uu6 uu6Var = (uu6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        if (uu6Var.g != null) {
            try {
                new File(uu6Var.g).delete();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        uu6Var.d = -1L;
        uu6Var.g = str;
        uu6Var.e = null;
        uu6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        yl8 yl8Var = photoViewer.d;
        if (yl8Var != null) {
            yl8Var.X(photoViewer.O4);
        }
        ek8 ek8Var = photoViewer.h1;
        if (ek8Var != null) {
            ek8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.O0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        uu6 uu6Var = (uu6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((uu6) this.c).I);
        if (decodeFile == null) {
            bm.f3(new pi8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(uu6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], uu6Var.F);
        int max2 = Math.max(iArr[2], uu6Var.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(bm.M(26.0f), bm.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            bm.f3(new y37(photoViewer, uu6Var, str, createBitmap2, (byte) 21));
        } catch (Exception e) {
            cg4.g(e, true);
            bm.f3(new pi8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        jj8 jj8Var = (jj8) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        ImageView imageView = photoViewer.x3;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
            photoViewer.x3.setVisibility(0);
            SurfaceView surfaceView = photoViewer.D2;
            if (surfaceView != null) {
                surfaceView.setVisibility(4);
            }
            if (!zArr[0]) {
                zArr[0] = true;
                jj8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        glc glcVar = (glc) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((xj8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            mj7.s1(i).k4(tL_photos_photo.users, false);
            TLRPC.User X1 = mj7.s1(photoViewer.U).X1(Long.valueOf(glcVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (X1 != null) {
                    X1.photo.photo_id = tL_photos_photo.photo.id;
                    glcVar.v(X1);
                    glcVar.u(true);
                }
            }
        }
    }

    private final void h() {
        kv8 kv8Var = (kv8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        gib gibVar = (gib) this.d;
        boolean[] zArr = (boolean[]) this.e;
        cn0 cn0Var = kv8Var.H;
        Bitmap bitmap = kv8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            kv8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        kv8Var.a = bitmap2;
        if (gibVar != null && !gibVar.c && gibVar.K && bitmap2 != null) {
            gibVar.k0 = bitmap2.getWidth();
            gibVar.l0 = kv8Var.a.getHeight();
            gibVar.z();
        }
        if (zArr[0] && gibVar != null && cn0Var != null && kv8Var.a != null) {
            cn0Var.e();
            cn0Var.f(gibVar.b(0.2f, kv8Var.a), false);
            gkb gkbVar = kv8Var.w;
            if (gkbVar != null) {
                gkbVar.run();
            }
        }
        kv8Var.r();
        kv8Var.invalidate();
    }

    private final void i() {
        ((PrivacyControlActivity) this.b).E0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void j() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        de deVar = (de) this.c;
        TLObject tLObject = (TLObject) this.d;
        TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            deVar.dismiss();
        } catch (Exception e) {
            cg4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.R = true;
            privacySettingsActivity.getContactsController().I = setaccountttl.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y37.run():void");
    }

    public y37(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
