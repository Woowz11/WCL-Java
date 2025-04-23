package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */

/**
 * Класс содержащий в себе 4 данных типа float
 */
public class Vector4f {

	/* Данные */

	/** Первые данные */
	public float x;
	/** Вторые данные */
	public float y;
	/** Третьи данные */
	public float z;
	/** Четвёртые данные */
	public float w;

	/* Создание класса */

	/** Создаёт Vector4f */
	public Vector4f(){}
	/**
	 * Создаёт Vector4f с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4f(float x){ Set(x) }
	/**
	 * Создаёт Vector4f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4f(float x, float y){ Set(x, y) }
	/**
	 * Создаёт Vector4f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4f(float x, float y, float z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4f с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4f(float x, float y, float z, float w){ Set(x, y, z, w) }

	/**
	 * Создаёт Vector4f с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4f(double x){ Set(x) }
	/**
	 * Создаёт Vector4f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4f(double x, double y){ Set(x, y) }
	/**
	 * Создаёт Vector4f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4f(double x, double y, double z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4f с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4f(double x, double y, double z, double w){ Set(x, y, z, w) }

	/**
	 * Создаёт Vector4f с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4f(int x){ Set(x) }
	/**
	 * Создаёт Vector4f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4f(int x, int y){ Set(x, y) }
	/**
	 * Создаёт Vector4f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4f(int x, int y, int z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4f с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4f(int x, int y, int z, int w){ Set(x, y, z, w) }

	/**
	 * Создаёт Vector4f с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4f(long x){ Set(x) }
	/**
	 * Создаёт Vector4f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4f(long x, long y){ Set(x, y) }
	/**
	 * Создаёт Vector4f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4f(long x, long y, long z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4f с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4f(long x, long y, long z, long w){ Set(x, y, z, w) }

	/* Назначение данных */

	/**
	 * Устанавливает Vector4f все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(float v1){ this.x = v1;this.y = v1;this.z = v1;this.w = v1; return this; }
	/**
	 * Устанавливает Vector4f все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(float v1, float v2){ this.x = v1; this.y = v2;this.z = v2;this.w = v2; return this; }
	/**
	 * Устанавливает Vector4f все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(float v1, float v2, float v3){ this.x = v1; this.y = v2; this.z = v3;this.w = v3; return this; }
	/**
	 * Устанавливает Vector4f все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4f Set(float v1, float v2, float v3, float v4){ this.x = v1; this.y = v2; this.z = v3; this.w = v4; return this; }

	/**
	 * Устанавливает Vector4f все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(double v1){ this.x = (float)v1;this.y = (float)v1;this.z = (float)v1;this.w = (float)v1; return this; }
	/**
	 * Устанавливает Vector4f все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(double v1, double v2){ this.x = (float)v1; this.y = (float)v2;this.z = (float)v2;this.w = (float)v2; return this; }
	/**
	 * Устанавливает Vector4f все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(double v1, double v2, double v3){ this.x = (float)v1; this.y = (float)v2; this.z = (float)v3;this.w = (float)v3; return this; }
	/**
	 * Устанавливает Vector4f все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4f Set(double v1, double v2, double v3, double v4){ this.x = (float)v1; this.y = (float)v2; this.z = (float)v3; this.w = (float)v4; return this; }

	/**
	 * Устанавливает Vector4f все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(int v1){ this.x = (float)v1;this.y = (float)v1;this.z = (float)v1;this.w = (float)v1; return this; }
	/**
	 * Устанавливает Vector4f все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(int v1, int v2){ this.x = (float)v1; this.y = (float)v2;this.z = (float)v2;this.w = (float)v2; return this; }
	/**
	 * Устанавливает Vector4f все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(int v1, int v2, int v3){ this.x = (float)v1; this.y = (float)v2; this.z = (float)v3;this.w = (float)v3; return this; }
	/**
	 * Устанавливает Vector4f все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4f Set(int v1, int v2, int v3, int v4){ this.x = (float)v1; this.y = (float)v2; this.z = (float)v3; this.w = (float)v4; return this; }

	/**
	 * Устанавливает Vector4f все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(long v1){ this.x = (float)v1;this.y = (float)v1;this.z = (float)v1;this.w = (float)v1; return this; }
	/**
	 * Устанавливает Vector4f все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(long v1, long v2){ this.x = (float)v1; this.y = (float)v2;this.z = (float)v2;this.w = (float)v2; return this; }
	/**
	 * Устанавливает Vector4f все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(long v1, long v2, long v3){ this.x = (float)v1; this.y = (float)v2; this.z = (float)v3;this.w = (float)v3; return this; }
	/**
	 * Устанавливает Vector4f все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4f Set(long v1, long v2, long v3, long v4){ this.x = (float)v1; this.y = (float)v2; this.z = (float)v3; this.w = (float)v4; return this; }

		/**
		 * Копирует данные из Vector2f в Vector4f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4f Set(Vector2f v){ Set(v.x, v.y, v.y, v.y); return this; }
		/**
		 * Копирует данные из Vector3f в Vector4f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4f Set(Vector3f v){ Set(v.x, v.y, v.z, v.z); return this; }
		/**
		 * Копирует данные из Vector4f в Vector4f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4f Set(Vector4f v){ Set(v.x, v.y, v.z, v.w); return this; }
		/**
		 * Копирует данные из Vector2d в Vector4f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4f Set(Vector2d v){ Set((float)v.x, (float)v.y, (float)v.y, (float)v.y); return this; }
		/**
		 * Копирует данные из Vector3d в Vector4f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4f Set(Vector3d v){ Set((float)v.x, (float)v.y, (float)v.z, (float)v.z); return this; }
		/**
		 * Копирует данные из Vector4d в Vector4f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4f Set(Vector4d v){ Set((float)v.x, (float)v.y, (float)v.z, (float)v.w); return this; }
		/**
		 * Копирует данные из Vector2i в Vector4f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4f Set(Vector2i v){ Set((float)v.x, (float)v.y, (float)v.y, (float)v.y); return this; }
		/**
		 * Копирует данные из Vector3i в Vector4f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4f Set(Vector3i v){ Set((float)v.x, (float)v.y, (float)v.z, (float)v.z); return this; }
		/**
		 * Копирует данные из Vector4i в Vector4f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4f Set(Vector4i v){ Set((float)v.x, (float)v.y, (float)v.z, (float)v.w); return this; }
		/**
		 * Копирует данные из Vector2l в Vector4f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4f Set(Vector2l v){ Set((float)v.x, (float)v.y, (float)v.y, (float)v.y); return this; }
		/**
		 * Копирует данные из Vector3l в Vector4f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4f Set(Vector3l v){ Set((float)v.x, (float)v.y, (float)v.z, (float)v.z); return this; }
		/**
		 * Копирует данные из Vector4l в Vector4f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4f Set(Vector4l v){ Set((float)v.x, (float)v.y, (float)v.z, (float)v.w); return this; }
}