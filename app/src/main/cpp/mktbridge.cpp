#include <jni.h>
#include <dlfcn.h>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_mktmobile_online_NativeCore_getCoreInfo(
        JNIEnv* env, jclass) {

    void* core = dlopen("libretro.so", RTLD_NOW);

    if (!core) {
        return env->NewStringUTF("Ошибка загрузки ядра");
    }

    const char* symbols[] = {
        "retro_init",
        "retro_run",
        "retro_load_game",
        "retro_unload_game",
        "retro_set_video_refresh",
        "retro_set_input_state"
    };

    for (const char* symbol : symbols) {
        if (!dlsym(core, symbol)) {
            dlclose(core);
            return env->NewStringUTF("Не найдена функция Libretro");
        }
    }

    dlclose(core);
    return env->NewStringUTF("PCSX-ReARMed ARM64: OK");
}
