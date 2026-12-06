package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;
public final class zwc extends wzc {
    public final byte E = 0;
    public final Object F;

    public zwc(l1d l1dVar, Context context, unc uncVar) {
        super(context, uncVar, 0);
        this.F = l1dVar;
    }

    @Override
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                axc axcVar = (axc) obj;
                axcVar.o = true;
                setPaused(true);
                setVisibility(8);
                axcVar.a.invalidate();
                return;
            default:
                setPaused(true);
                setVisibility(8);
                ((l1d) obj).a.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((l1d) this.F).a;
                super.onSurfaceTextureUpdated(surfaceTexture);
                if (this.n && imageView.getVisibility() == 0) {
                    imageView.setVisibility(4);
                    return;
                }
                return;
            default:
                super.onSurfaceTextureUpdated(surfaceTexture);
                return;
        }
    }

    public zwc(axc axcVar, Context context, vwc vwcVar) {
        super(context, vwcVar, 2);
        this.F = axcVar;
    }
}
