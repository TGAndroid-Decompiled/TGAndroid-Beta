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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class w27 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public w27(aw7 aw7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = aw7Var;
        this.d = arrayList;
        this.e = arrayList2;
        this.c = arrayList3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w27.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w27.b():void");
    }

    private final void c() {
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        fkc fkcVar = (fkc) this.e;
        wc8 wc8Var = ((rc8) this.b).x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            kh7.s1(wc8Var.w2).k4(tL_stories_stories.users, false);
            kh7.s1(wc8Var.w2).d4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    fkcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        fkcVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        ws6 ws6Var = (ws6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        if (ws6Var.g != null) {
            try {
                new File(ws6Var.g).delete();
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        ws6Var.d = -1L;
        ws6Var.g = str;
        ws6Var.e = null;
        ws6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        oj8 oj8Var = photoViewer.d;
        if (oj8Var != null) {
            oj8Var.X(photoViewer.O4);
        }
        wh8 wh8Var = photoViewer.h1;
        if (wh8Var != null) {
            wh8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.O0;
        if (!checkBox.y) {
            checkBox.callOnClick();
        }
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        ws6 ws6Var = (ws6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        Bitmap decodeFile = BitmapFactory.decodeFile(((ws6) this.c).I);
        if (decodeFile == null) {
            pl.e3(new hg8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(ws6Var.I, iArr, 0L);
        int max = Math.max(iArr[1], ws6Var.F);
        int max2 = Math.max(iArr[2], ws6Var.G);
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
            Bitmap createBitmap2 = Bitmap.createBitmap(pl.M(26.0f), pl.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            pl.e3(new w27(photoViewer, ws6Var, str, createBitmap2, (byte) 20));
        } catch (Exception e) {
            ef4.g(e, true);
            pl.e3(new hg8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        bh8 bh8Var = (bh8) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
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
                bh8Var.run();
            }
        }
    }

    private final void g() {
        TLObject tLObject = (TLObject) this.c;
        nic nicVar = (nic) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = ((ph8) this.b).b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            kh7.s1(i).k4(tL_photos_photo.users, false);
            TLRPC.User X1 = kh7.s1(photoViewer.U).X1(Long.valueOf(nicVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (X1 != null) {
                    X1.photo.photo_id = tL_photos_photo.photo.id;
                    nicVar.v(X1);
                    nicVar.u(true);
                }
            }
        }
    }

    private final void h() {
        dt8 dt8Var = (dt8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        lfb lfbVar = (lfb) this.d;
        boolean[] zArr = (boolean[]) this.e;
        rm0 rm0Var = dt8Var.H;
        Bitmap bitmap = dt8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            dt8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        dt8Var.a = bitmap2;
        if (lfbVar != null && !lfbVar.c && lfbVar.K && bitmap2 != null) {
            lfbVar.k0 = bitmap2.getWidth();
            lfbVar.l0 = dt8Var.a.getHeight();
            lfbVar.z();
        }
        if (zArr[0] && lfbVar != null && rm0Var != null && dt8Var.a != null) {
            rm0Var.e();
            rm0Var.f(lfbVar.b(0.2f, dt8Var.a), false);
            khb khbVar = dt8Var.w;
            if (khbVar != null) {
                khbVar.run();
            }
        }
        dt8Var.r();
        dt8Var.invalidate();
    }

    private final void i() {
        ((PrivacyControlActivity) this.b).D0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void j() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        qd qdVar = (qd) this.c;
        TLObject tLObject = (TLObject) this.d;
        TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            qdVar.dismiss();
        } catch (Exception e) {
            ef4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.R = true;
            privacySettingsActivity.getContactsController().I = setaccountttl.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    private final void k() {
        RectF rectF = ProfileActivity.a7;
        ((ProfileActivity) this.b).B2((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w27.run():void");
    }

    public w27(kh7 kh7Var, ArrayList arrayList, TLRPC.updates_Difference updates_difference, lm6 lm6Var) {
        this.a = (byte) 6;
        this.b = kh7Var;
        this.d = arrayList;
        this.c = updates_difference;
        this.e = lm6Var;
    }

    public w27(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
