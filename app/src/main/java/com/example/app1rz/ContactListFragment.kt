package com.example.app1rz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.app1rz.databinding.FragmentContactListBinding

class ContactListFragment : Fragment() {

    private val viewModel: MainViewModel by viewModels(
        ownerProducer = { findNavController().getBackStackEntry(R.id.contactListFragment) }
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ) = FragmentContactListBinding.inflate(inflater, container, false).apply {
        composeView.setViewCompositionStrategy(DisposeOnViewTreeLifecycleDestroyed)
        composeView.setContent {
            MaterialTheme {
                ContactsScreen(
                    onContactClick = { index ->
                        val action = ContactListFragmentDirections
                            .actionContactListFragmentToContactPreviewFragment(contactIndex = index)
                        findNavController().navigate(action)
                    }
                )
            }
        }
    }.root
}
