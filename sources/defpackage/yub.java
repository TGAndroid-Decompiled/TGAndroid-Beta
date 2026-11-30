package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class yub {
    public long a;
    public volatile long b;
    public int c;
    public volatile int f;
    public volatile int g;
    public final boolean h;
    public boolean i;
    public long j;
    private Path m;
    public final avb n;
    public final ArrayList d = new ArrayList();
    public boolean k = false;
    public final Paint l = new Paint(3);
    public MediaMetadataRetriever e = new MediaMetadataRetriever();

    public yub(avb avbVar, boolean z, final String str, final int i, final int i2, final Long l, final long j, final long j2, final long j3, final Runnable runnable) {
        this.n = avbVar;
        this.h = z;
        Utilities.i.c(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.wub.run():void");
            }
        });
    }

    public final void a() {
        this.i = true;
        Utilities.i.a(new ibb(this, (byte) 27));
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Bitmap bitmap = ((xub) obj).a;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        this.d.clear();
        MediaMetadataRetriever mediaMetadataRetriever = this.e;
        if (mediaMetadataRetriever != null) {
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e) {
                this.e = null;
                yc4.g(e, true);
            }
        }
    }

    public final void b() {
        if (!this.k && this.e != null && this.d.size() < this.c) {
            this.k = true;
            this.j += this.b;
            Utilities.i.a(new ibb(this, (byte) 27));
            Utilities.i.c(new ibb(this, (byte) 27));
        }
    }

    public final void c() {
        MediaMetadataRetriever mediaMetadataRetriever = this.e;
        if (mediaMetadataRetriever == null) {
            return;
        }
        Bitmap bitmap = null;
        try {
            bitmap = mediaMetadataRetriever.getFrameAtTime(this.j * 1000, 2);
            if (bitmap != null) {
                Bitmap createBitmap = Bitmap.createBitmap(this.f, this.g, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                float max = Math.max(this.f / bitmap.getWidth(), this.g / bitmap.getHeight());
                Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                Rect rect2 = new Rect((int) ((createBitmap.getWidth() - (bitmap.getWidth() * max)) / 2.0f), (int) ((createBitmap.getHeight() - (bitmap.getHeight() * max)) / 2.0f), (int) (((bitmap.getWidth() * max) + createBitmap.getWidth()) / 2.0f), (int) (((bitmap.getHeight() * max) + createBitmap.getHeight()) / 2.0f));
                if (this.h) {
                    Path path = this.m;
                    if (path == null) {
                        path = new Path();
                        this.m = path;
                    }
                    path.rewind();
                    this.m.addCircle(this.f / 2.0f, this.g / 2.0f, Math.min(this.f, this.g) / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.m);
                }
                canvas.drawBitmap(bitmap, rect, rect2, this.l);
                bitmap.recycle();
                bitmap = createBitmap;
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        gl.d3(new pbb(this, bitmap, (byte) 15));
    }
}
