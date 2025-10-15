package com.waitlistly.shared.queue

class ObserveWaitlistUseCase(private val repository: QueueRepository) {
    operator fun invoke() = repository.waitlist
}

class AddGuestUseCase(private val repository: QueueRepository) {
    suspend operator fun invoke(locationId: String, name: String, phone: String, partySize: Int) {
        repository.addGuest(locationId, name, phone, partySize)
    }
}

class MarkNotifiedUseCase(private val repository: QueueRepository) {
    suspend operator fun invoke(id: String) = repository.markNotified(id)
}

class MarkSeatedUseCase(private val repository: QueueRepository) {
    suspend operator fun invoke(id: String) = repository.markSeated(id)
}

class RemoveGuestUseCase(private val repository: QueueRepository) {
    suspend operator fun invoke(id: String) = repository.remove(id)
}
