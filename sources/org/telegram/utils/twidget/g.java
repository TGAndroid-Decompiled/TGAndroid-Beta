package org.telegram.utils.twidget;
public final class g implements q6d, p6d {
    public final Object a;

    public g(Object obj) {
        this.a = obj;
    }

    @Override
    public final void a(byte[] bArr) {
        WidgetEngineBackend.k((WidgetEngineBackend) this.a, bArr);
    }

    @Override
    public final void mo24run() {
        WidgetEngineBackend.m((q6d) this.a);
    }
}
