package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
public class w17 extends s17 {
    @Override
    public final g37 c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo = this.a.getCurrentControllerInfo();
        ?? obj = new Object();
        String packageName = currentControllerInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                obj.a = new k37(currentControllerInfo.getPackageName(), currentControllerInfo.getPid(), currentControllerInfo.getUid());
                return obj;
            }
            eg6.i("packageName should be nonempty");
            return null;
        }
        i8d.i("package shouldn't be null");
        return null;
    }

    @Override
    public final void e(g37 g37Var) {
    }
}
