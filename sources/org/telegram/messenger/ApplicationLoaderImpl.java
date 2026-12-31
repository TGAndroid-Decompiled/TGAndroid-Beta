package org.telegram.messenger;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;
import org.telegram.tgnet.TLRPC;
public class ApplicationLoaderImpl extends a {
    @Override
    public final boolean u(Activity activity, TLRPC.Document document) {
        boolean z = false;
        try {
            le4.t(null, document);
            le4.I(zhf.w0);
            File M = le4.M(document, null, true, true);
            z = M.exists();
            if (z) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setFlags(1);
                if (Build.VERSION.SDK_INT >= 24) {
                    a.d();
                    intent.setDataAndType(FileProvider.c(activity, "org.telegram.messenger.beta.provider", M), "application/vnd.android.package-archive");
                } else {
                    intent.setDataAndType(Uri.fromFile(M), "application/vnd.android.package-archive");
                }
                try {
                    activity.startActivityForResult(intent, 500);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        return z;
    }
}
