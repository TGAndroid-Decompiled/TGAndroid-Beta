package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
public final class yx2 implements zx2 {
    public final ContentInfo.Builder a;

    public yx2(ClipData clipData, int i) {
        this.a = xx2.a(clipData, i);
    }

    @Override
    public final dy2 build() {
        return new dy2(new by2(this.a.build()));
    }

    @Override
    public final void c(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override
    public final void d(int i) {
        this.a.setFlags(i);
    }

    @Override
    public final void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }
}
