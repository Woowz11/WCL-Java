package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */

/**
 * Класс содержащий в себе 4 данных типа int
 */
public class Vector4i {

	/* Данные */

	/** Первые данные */
	public int x;
	/** Вторые данные */
	public int y;
	/** Третьи данные */
	public int z;
	/** Четвёртые данные */
	public int w;

	/* Создание класса */

	/** Создаёт Vector4i */
	public Vector4i(){}
	/**
	 * Создаёт Vector4i с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4i(float x){ Set(x) }
	/**
	 * Создаёт Vector4i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4i(float x, float y){ Set(x, y) }
	/**
	 * Создаёт Vector4i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4i(float x, float y, float z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4i с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4i(float x, float y, float z, float w){ Set(x, y, z, w) }

	/**
	 * Создаёт Vector4i с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4i(double x){ Set(x) }
	/**
	 * Создаёт Vector4i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4i(double x, double y){ Set(x, y) }
	/**
	 * Создаёт Vector4i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4i(double x, double y, double z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4i с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4i(double x, double y, double z, double w){ Set(x, y, z, w) }

	/**
	 * Создаёт Vector4i с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4i(int x){ Set(x) }
	/**
	 * Создаёт Vector4i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4i(int x, int y){ Set(x, y) }
	/**
	 * Создаёт Vector4i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4i(int x, int y, int z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4i с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4i(int x, int y, int z, int w){ Set(x, y, z, w) }

	/**
	 * Создаёт Vector4i с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4i(long x){ Set(x) }
	/**
	 * Создаёт Vector4i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4i(long x, long y){ Set(x, y) }
	/**
	 * Создаёт Vector4i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4i(long x, long y, long z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4i с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4i(long x, long y, long z, long w){ Set(x, y, z, w) }

	/* Назначение данных */

	/**
	 * Устанавливает Vector4i все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(float v1){ this.x = (int)v1;this.y = (int)v1;this.z = (int)v1;this.w = (int)v1; return this; }
	/**
	 * Устанавливает Vector4i все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(float v1, float v2){ this.x = (int)v1; this.y = (int)v2;this.z = (int)v2;this.w = (int)v2; return this; }
	/**
	 * Устанавливает Vector4i все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(float v1, float v2, float v3){ this.x = (int)v1; this.y = (int)v2; this.z = (int)v3;this.w = (int)v3; return this; }
	/**
	 * Устанавливает Vector4i все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4i Set(float v1, float v2, float v3, float v4){ this.x = (int)v1; this.y = (int)v2; this.z = (int)v3; this.w = (int)v4; return this; }

	/**
	 * Устанавливает Vector4i все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(double v1){ this.x = (int)v1;this.y = (int)v1;this.z = (int)v1;this.w = (int)v1; return this; }
	/**
	 * Устанавливает Vector4i все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(double v1, double v2){ this.x = (int)v1; this.y = (int)v2;this.z = (int)v2;this.w = (int)v2; return this; }
	/**
	 * Устанавливает Vector4i все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(double v1, double v2, double v3){ this.x = (int)v1; this.y = (int)v2; this.z = (int)v3;this.w = (int)v3; return this; }
	/**
	 * Устанавливает Vector4i все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4i Set(double v1, double v2, double v3, double v4){ this.x = (int)v1; this.y = (int)v2; this.z = (int)v3; this.w = (int)v4; return this; }

	/**
	 * Устанавливает Vector4i все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(int v1){ this.x = v1;this.y = v1;this.z = v1;this.w = v1; return this; }
	/**
	 * Устанавливает Vector4i все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(int v1, int v2){ this.x = v1; this.y = v2;this.z = v2;this.w = v2; return this; }
	/**
	 * Устанавливает Vector4i все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(int v1, int v2, int v3){ this.x = v1; this.y = v2; this.z = v3;this.w = v3; return this; }
	/**
	 * Устанавливает Vector4i все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4i Set(int v1, int v2, int v3, int v4){ this.x = v1; this.y = v2; this.z = v3; this.w = v4; return this; }

	/**
	 * Устанавливает Vector4i все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(long v1){ this.x = (int)v1;this.y = (int)v1;this.z = (int)v1;this.w = (int)v1; return this; }
	/**
	 * Устанавливает Vector4i все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(long v1, long v2){ this.x = (int)v1; this.y = (int)v2;this.z = (int)v2;this.w = (int)v2; return this; }
	/**
	 * Устанавливает Vector4i все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(long v1, long v2, long v3){ this.x = (int)v1; this.y = (int)v2; this.z = (int)v3;this.w = (int)v3; return this; }
	/**
	 * Устанавливает Vector4i все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4i Set(long v1, long v2, long v3, long v4){ this.x = (int)v1; this.y = (int)v2; this.z = (int)v3; this.w = (int)v4; return this; }

		/**
		 * Копирует данные из Vector2f в Vector4i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4i Set(Vector2f v){ Set((int)v.x, (int)v.y, (int)v.y, (int)v.y); return this; }
		/**
		 * Копирует данные из Vector3f в Vector4i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4i Set(Vector3f v){ Set((int)v.x, (int)v.y, (int)v.z, (int)v.z); return this; }
		/**
		 * Копирует данные из Vector4f в Vector4i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4i Set(Vector4f v){ Set((int)v.x, (int)v.y, (int)v.z, (int)v.w); return this; }
		/**
		 * Копирует данные из Vector2d в Vector4i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4i Set(Vector2d v){ Set((int)v.x, (int)v.y, (int)v.y, (int)v.y); return this; }
		/**
		 * Копирует данные из Vector3d в Vector4i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4i Set(Vector3d v){ Set((int)v.x, (int)v.y, (int)v.z, (int)v.z); return this; }
		/**
		 * Копирует данные из Vector4d в Vector4i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4i Set(Vector4d v){ Set((int)v.x, (int)v.y, (int)v.z, (int)v.w); return this; }
		/**
		 * Копирует данные из Vector2i в Vector4i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4i Set(Vector2i v){ Set(v.x, v.y, v.y, v.y); return this; }
		/**
		 * Копирует данные из Vector3i в Vector4i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4i Set(Vector3i v){ Set(v.x, v.y, v.z, v.z); return this; }
		/**
		 * Копирует данные из Vector4i в Vector4i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4i Set(Vector4i v){ Set(v.x, v.y, v.z, v.w); return this; }
		/**
		 * Копирует данные из Vector2l в Vector4i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4i Set(Vector2l v){ Set((int)v.x, (int)v.y, (int)v.y, (int)v.y); return this; }
		/**
		 * Копирует данные из Vector3l в Vector4i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4i Set(Vector3l v){ Set((int)v.x, (int)v.y, (int)v.z, (int)v.z); return this; }
		/**
		 * Копирует данные из Vector4l в Vector4i
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4i Set(Vector4l v){ Set((int)v.x, (int)v.y, (int)v.z, (int)v.w); return this; }
}